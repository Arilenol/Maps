package fr.sae.app.utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.logging.Level;
import java.util.logging.Logger;

import fr.sae.app.EucUtils;
import fr.sae.app.GeoUtils;
import fr.sae.app.TableauVilles;
import fr.sae.app.Ville;
import fr.sae.app.Ville2D;
import fr.sae.app.Ville3D;
import fr.sae.app.Villes;

/**
 * Algorithme génétique hybride: 
 *  Combine un algorithme génétique classique avec l'algorithme de 2-opt
 * et un traitement parallèle pour améliorer les performances.
 * Supporte les coordonnées 2D (euclidiennes) et 3D (géographiques).
 * Les paramètres s'ajustent en fonction du nombre de villes.
 *
 */
public class AlgoGenetiqueHybride {

    private static final Logger LOGGER = Logger.getLogger(AlgoGenetiqueHybride.class.getName());
    private static final int TAILLE_POPULATION_BASE = 50;
    private static final int NOMBRE_GENERATIONS_BASE = 100;
    private static final double TAUX_MUTATION = 0.2;
    private static final double TAUX_CROISEMENT = 0.8;
    private static final int TAILLE_TOURNOI = 3;
    private static final int MAX_ITERATIONS_2OPT = 100;
    private static final boolean UTILISER_PARALLELE = true;
    private static final double EPSILON = 1e-10;
    private static final int NOMBRE_THREADS = Runtime.getRuntime().availableProcessors();
    private final List<Ville> villes;
    private final boolean estVille2D;
    private final Random random;
    private double[][] matriceDistances;
    private List<List<Integer>> population;
    private double[] fitness;
    private List<Integer> meilleurCircuit;
    private double meilleureFitness;
    private long tempsExecution;
    private int taillePopulation;
    private int nombreGenerations;
    
    /**
     * Initialise et exécute l'algorithme avec le tableau de villes donné.
     * @param tableauVilles Le tableau contenant les villes à visiter
     * @throws IllegalArgumentException si le tableau de villes est null
     */
    public AlgoGenetiqueHybride(TableauVilles tableauVilles) {
        if (tableauVilles == null) {
            throw new IllegalArgumentException("Le tableau de villes ne peut pas être null");
        }
        
        this.villes = tableauVilles.getTableauVille();
        this.estVille2D = !villes.isEmpty() && villes.get(0) instanceof Ville2D;
        this.random = new Random();
        
        ajusterParametres();
        
        long debut = System.currentTimeMillis();
        
        if (!villes.isEmpty()) {
            initialiserMatriceDistances();
            initialiserPopulation();
            executer();
        } else {
            meilleurCircuit = new ArrayList<>();
            meilleureFitness = 0;
        }
        
        long fin = System.currentTimeMillis();
        this.tempsExecution = fin - debut;
    }
    
    /**
     * Ajuste la taille de population et le nombre de générations selon le nombre de villes
     */
    private void ajusterParametres() {
        int nbVilles = villes.size();
        
        if (nbVilles < 20) {
            taillePopulation = TAILLE_POPULATION_BASE;
            nombreGenerations = NOMBRE_GENERATIONS_BASE;
        } else if (nbVilles < 50) {
            taillePopulation = TAILLE_POPULATION_BASE + 10;
            nombreGenerations = NOMBRE_GENERATIONS_BASE + 20;
        } else if (nbVilles < 100) {
            taillePopulation = TAILLE_POPULATION_BASE + 20;
            nombreGenerations = NOMBRE_GENERATIONS_BASE + 50;
        } else {
            taillePopulation = TAILLE_POPULATION_BASE + 30;
            nombreGenerations = NOMBRE_GENERATIONS_BASE + 100;
        }
    }
    
    /**
     * Calcule toutes les distances entre paires de villes et les stocke en matrice
     */
    private void initialiserMatriceDistances() {
        int nbVilles = villes.size();
        matriceDistances = new double[nbVilles][nbVilles];
        
        if (UTILISER_PARALLELE && nbVilles > 100) {
            initialiserMatriceDistancesParallele(nbVilles);
        } else {
            initialiserMatriceDistancesSequentiel(nbVilles);
        }
    }
    
    /**
     * Version parallèle du calcul de matrice (pour > 100 villes)
     */
    private void initialiserMatriceDistancesParallele(int nbVilles) {
        try (ExecutorService executor = Executors.newFixedThreadPool(NOMBRE_THREADS)) {
            List<Future<?>> futures = new ArrayList<>();
            
            for (int i = 0; i < nbVilles; i++) {
                final int row = i;
                futures.add(executor.submit(() -> {
                    for (int j = row; j < nbVilles; j++) {
                        if (row == j) {
                            matriceDistances[row][j] = 0;
                        } else {
                            double distance = calculerDistance(villes.get(row), villes.get(j));
                            matriceDistances[row][j] = distance;
                            matriceDistances[j][row] = distance;
                        }
                    }
                }));
            }
            
            for (Future<?> future : futures) {
                try {
                    future.get();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    LOGGER.log(Level.WARNING, "Interruption pendant l'initialisation parallèle", e);
                    initialiserMatriceDistancesSequentiel(nbVilles);
                    break;
                } catch (Exception e) {
                    LOGGER.log(Level.WARNING, "Erreur pendant l'initialisation parallèle", e);
                    initialiserMatriceDistancesSequentiel(nbVilles);
                    break;
                }
            }
        }
    }
    
    /**
     * Version séquentielle du calcul de matrice (pour ≤ 100 villes)
     */
    private void initialiserMatriceDistancesSequentiel(int nbVilles) {
        for (int i = 0; i < nbVilles; i++) {
            for (int j = i; j < nbVilles; j++) {
                if (i == j) {
                    matriceDistances[i][j] = 0;
                } else {
                    double distance = calculerDistance(villes.get(i), villes.get(j));
                    matriceDistances[i][j] = distance;
                    matriceDistances[j][i] = distance;
                }
            }
        }
    }
    
    /**
     * Calcule la distance entre deux villes selon leur type (2D ou 3D)
     */
    private double calculerDistance(Ville ville1, Ville ville2) {
        try {
            if (estVille2D) {
                return EucUtils.distanceEntreDeuxPoints((Ville2D) ville1, (Ville2D) ville2);
            } else {
                return GeoUtils.distanceEntreVilles((Ville3D) ville1, (Ville3D) ville2);
            }
        } catch (ClassCastException e) {
            LOGGER.log(Level.SEVERE, "Type de ville incohérent", e);
            throw new IllegalStateException("Types de villes mélangés dans le tableau", e);
        }
    }
    
    /**
     * Crée la population initiale avec un circuit PPV optimisé et des circuits aléatoires
     */
    private void initialiserPopulation() {
        int nbVilles = villes.size();
        population = new ArrayList<>(taillePopulation);
        fitness = new double[taillePopulation];
        
        List<Integer> circuitPPV = construirePPV();
        population.add(circuitPPV);
        
        appliquer2Opt(circuitPPV);
        
        double longueur = calculerLongueurCircuit(circuitPPV);
        fitness[0] = calculerFitness(longueur);
        meilleureFitness = fitness[0];
        meilleurCircuit = new ArrayList<>(circuitPPV);
        
        initialiserPopulationRestante(nbVilles);
    }
    
    /**
     * Calcule la fitness à partir d'une longueur de circuit en protégeant contre les divisions par zéro.
     * 
     * @param longueur La longueur du circuit
     * @return La valeur de fitness (plus élevée pour les circuits plus courts)
     */
    private double calculerFitness(double longueur) {
        return longueur > EPSILON ? 1.0 / longueur : 1.0 / EPSILON;
    }
    
    /**
     * Remplit le reste de la population avec des circuits aléatoires
     */
    private void initialiserPopulationRestante(int nbVilles) {
        for (int i = 1; i < taillePopulation; i++) {
            List<Integer> circuit = new ArrayList<>(nbVilles);
            for (int j = 0; j < nbVilles; j++) {
                circuit.add(j);
            }
            
            Collections.shuffle(circuit, random);
            
            if (i < 5 || random.nextDouble() < 0.1) {
                appliquer2OptLimite(circuit, 20);
            }
            
            population.add(circuit);
            
            double longueur = calculerLongueurCircuit(circuit);
            fitness[i] = calculerFitness(longueur);
            
            if (fitness[i] > meilleureFitness) {
                meilleureFitness = fitness[i];
                meilleurCircuit = new ArrayList<>(circuit);
            }
        }
    }
    
    /**
     * Construit un circuit avec l'heuristique du Plus Proche Voisin
     */
    private List<Integer> construirePPV() {
        int nbVilles = villes.size();
        List<Integer> circuit = new ArrayList<>(nbVilles);
        boolean[] visite = new boolean[nbVilles];
        
        int villeActuelle = random.nextInt(nbVilles);
        circuit.add(villeActuelle);
        visite[villeActuelle] = true;
        
        for (int i = 1; i < nbVilles; i++) {
            int meilleureSuivante = trouverVillePlusProche(villeActuelle, visite);
            villeActuelle = meilleureSuivante;
            circuit.add(villeActuelle);
            visite[villeActuelle] = true;
        }
        
        return circuit;
    }
    
    /**
     * Trouve l'index de la ville non visitée la plus proche
     */
    private int trouverVillePlusProche(int villeActuelle, boolean[] visite) {
        if (villeActuelle < 0 || villeActuelle >= visite.length) {
            throw new IllegalArgumentException("Index de ville invalide: " + villeActuelle);
        }
        
        int meilleureSuivante = -1;
        double meilleureDistance = Double.MAX_VALUE;
        
        for (int j = 0; j < visite.length; j++) {
            if (!visite[j]) {
                double distance = matriceDistances[villeActuelle][j];
                if (distance < meilleureDistance) {
                    meilleureDistance = distance;
                    meilleureSuivante = j;
                }
            }
        }
        
        if (meilleureSuivante == -1) {
            throw new IllegalStateException("Aucune ville non visitée trouvée");
        }
        
        return meilleureSuivante;
    }
    
    /**
     * Point d'entrée principal de l'algorithme génétique
     */
    private void executer() {
        if (UTILISER_PARALLELE && villes.size() > 50) {
            executerParallele();
        } else {
            executerSequentiel();
        }
        
        appliquer2Opt(meilleurCircuit);
    }
    
    /**
     * Version séquentielle de l'algorithme génétique
     */
    private void executerSequentiel() {
        for (int generation = 0; generation < nombreGenerations; generation++) {
            List<List<Integer>> nouvellePopulation = creerNouvellePopulation(generation);
            population = nouvellePopulation;
            evaluerPopulation();
        }
    }
    
    /**
     * Crée une nouvelle génération par sélection, croisement et mutation
     */
    private List<List<Integer>> creerNouvellePopulation(int generation) {
        List<List<Integer>> nouvellePopulation = new ArrayList<>(taillePopulation);
        
        nouvellePopulation.add(new ArrayList<>(meilleurCircuit));
        
        for (int i = 1; i < taillePopulation; i++) {
            List<Integer> parent1 = selectionTournoi();
            List<Integer> parent2 = selectionTournoi();
            
            List<Integer> enfant = creerEnfant(parent1, parent2);
            
            if (random.nextDouble() < TAUX_MUTATION) {
                muter(enfant);
            }
            
            if (generation > nombreGenerations / 2 && random.nextDouble() < 0.05) {
                appliquer2OptLimite(enfant, 20);
            }
            
            nouvellePopulation.add(enfant);
        }
        
        return nouvellePopulation;
    }
    
    /**
     * Applique le croisement OX ou copie le parent selon le taux de croisement
     */
    private List<Integer> creerEnfant(List<Integer> parent1, List<Integer> parent2) {
        if (random.nextDouble() < TAUX_CROISEMENT) {
            return croisementOX(parent1, parent2);
        } else {
            return new ArrayList<>(parent1);
        }
    }
    
    /**
     * Calcule la fitness de tous les circuits et met à jour le meilleur
     */
    private void evaluerPopulation() {
        for (int i = 0; i < taillePopulation; i++) {
            double longueur = calculerLongueurCircuit(population.get(i));
            fitness[i] = calculerFitness(longueur);
            
            if (fitness[i] > meilleureFitness) {
                meilleureFitness = fitness[i];
                meilleurCircuit = new ArrayList<>(population.get(i));
            }
        }
    }
    
    /**
     * Version parallèle de l'algorithme génétique (pour > 50 villes)
     */
    private void executerParallele() {
        try (ExecutorService executor = Executors.newFixedThreadPool(NOMBRE_THREADS)) {
            for (int generation = 0; generation < nombreGenerations; generation++) {
                executerGenerationParallele(executor, generation);
            }
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Erreur d'exécution parallèle, passage en mode séquentiel", e);
            executerSequentiel();
        }
    }
    
    /**
     * Exécute une génération complète en parallèle
     */
    private void executerGenerationParallele(ExecutorService executor, int generation) {
        try {
            final CopyOnWriteArrayList<List<Integer>> nouvellePopulation = new CopyOnWriteArrayList<>();
            nouvellePopulation.add(new ArrayList<>(meilleurCircuit));
            
            List<Future<?>> futures = creerNouvellePopulationParallele(executor, nouvellePopulation, generation);
            
            for (Future<?> future : futures) {
                future.get();
            }
            
            population = nouvellePopulation;
            evaluerPopulationParallele(executor);
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            LOGGER.log(Level.WARNING, "Interruption pendant l'exécution générationnelle", e);
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Erreur pendant l'exécution générationnelle", e);
            executerSequentiel();
        }
    }
    
    /**
     * Crée les nouveaux individus en parallèle
     */
    private List<Future<?>> creerNouvellePopulationParallele(ExecutorService executor, 
            final List<List<Integer>> nouvellePopulation, int generation) {
        List<Future<?>> futures = new ArrayList<>();
        final int generationActuelle = generation;
        
        for (int i = 1; i < taillePopulation; i++) {
            futures.add(executor.submit(() -> {
                try {
                    List<Integer> parent1 = selectionTournoi();
                    List<Integer> parent2 = selectionTournoi();
                    
                    List<Integer> enfant = creerEnfant(parent1, parent2);
                    
                    if (random.nextDouble() < TAUX_MUTATION) {
                        muter(enfant);
                    }
                    
                    if (generationActuelle > nombreGenerations / 2 && random.nextDouble() < 0.05) {
                        appliquer2OptLimite(enfant, 20);
                    }
                    
                    nouvellePopulation.add(enfant);
                } catch (Exception e) {
                    LOGGER.log(Level.WARNING, "Erreur lors de la création d'un individu", e);
                }
            }));
        }
        
        return futures;
    }
    
    /**
     * Met à jour le meilleur circuit trouvé.
     */
    private void mettreAJourMeilleurCircuit() {
        for (int i = 0; i < taillePopulation; i++) {
            if (fitness[i] > meilleureFitness) {
                meilleureFitness = fitness[i];
                meilleurCircuit = new ArrayList<>(population.get(i));
            }
        }
    }
    
    /**
     * Sélectionne un parent par tournoi (compare 3 individus aléatoires)
     */
    private List<Integer> selectionTournoi() {
        int meilleurIndex = random.nextInt(taillePopulation);
        double meilleureFitnessTournoi = fitness[meilleurIndex];
        
        for (int i = 1; i < TAILLE_TOURNOI; i++) {
            int index = random.nextInt(taillePopulation);
            if (fitness[index] > meilleureFitnessTournoi) {
                meilleurIndex = index;
                meilleureFitnessTournoi = fitness[index];
            }
        }
        
        return new ArrayList<>(population.get(meilleurIndex));
    }
    
    /**
     * Effectue le croisement OX (Order Crossover) entre deux parents
     */
    private List<Integer> croisementOX(List<Integer> parent1, List<Integer> parent2) {
        int n = parent1.size();
        List<Integer> enfant = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            enfant.add(-1);
        }
        
        int point1 = random.nextInt(n);
        int point2 = random.nextInt(n);
        
        if (point1 > point2) {
            int temp = point1;
            point1 = point2;
            point2 = temp;
        }
        
        for (int i = point1; i <= point2; i++) {
            enfant.set(i, parent1.get(i));
        }
        
        completerEnfantAvecParent2(enfant, parent2, point1, point2);
        
        return enfant;
    }
    
    /**
     * Complète l'enfant avec les villes restantes du parent2 dans l'ordre
     */
    private void completerEnfantAvecParent2(List<Integer> enfant, List<Integer> parent2, int point1, int point2) {
        int n = enfant.size();
        
        Set<Integer> valeursPrises = new HashSet<>();
        for (int i = point1; i <= point2; i++) {
            valeursPrises.add(enfant.get(i));
        }
        
        int indexParent2 = 0;
        for (int i = 0; i < n; i++) {
            int indexEnfant = (point2 + 1 + i) % n;
            
            if (enfant.get(indexEnfant) == -1) {
                while (valeursPrises.contains(parent2.get(indexParent2))) {
                    indexParent2 = (indexParent2 + 1) % n;
                }
                
                enfant.set(indexEnfant, parent2.get(indexParent2));
                valeursPrises.add(parent2.get(indexParent2));
                indexParent2 = (indexParent2 + 1) % n;
            }
        }
    }
    
    /**
     * Applique une mutation par échange de deux villes aléatoires
     */
    private void muter(List<Integer> circuit) {
        int i = random.nextInt(circuit.size());
        int j = random.nextInt(circuit.size());
        
        int temp = circuit.get(i);
        circuit.set(i, circuit.get(j));
        circuit.set(j, temp);
        
        if (random.nextDouble() < 0.3) {
            i = random.nextInt(circuit.size());
            j = random.nextInt(circuit.size());
            temp = circuit.get(i);
            circuit.set(i, circuit.get(j));
            circuit.set(j, temp);
        }
    }
    
    /**
     * Applique l'optimisation 2-opt sans limite d'itérations
     */
    private void appliquer2Opt(List<Integer> circuit) {
        appliquer2OptLimite(circuit, MAX_ITERATIONS_2OPT);
    }
    
    /**
     * Applique l'optimisation 2-opt avec limite d'itérations
     */
    private void appliquer2OptLimite(List<Integer> circuit, int maxIterations) {
        boolean amelioration = true;
        int iterations = 0;
        
        while (amelioration && iterations < maxIterations) {
            amelioration = rechercherEtAppliquerAmelioration(circuit);
            iterations++;
        }
    }
    
    /**
     * Cherche et applique la première amélioration 2-opt trouvée
     */
    private boolean rechercherEtAppliquerAmelioration(List<Integer> circuit) {
        int circuitSize = circuit.size();
        
        for (int i = 0; i < circuitSize - 2; i++) {
            for (int j = i + 2; j < circuitSize; j++) {
                if (j == circuitSize - 1 && i == 0) {
                    continue;
                }
                
                double delta = calculerDelta2Opt(circuit, i, j);
                
                if (delta < 0) {
                    inverserSegment(circuit, i + 1, j);
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Calcule le gain/perte d'un mouvement 2-opt sans l'appliquer
     */
    private double calculerDelta2Opt(List<Integer> circuit, int i, int j) {
        int n = circuit.size();
        int i1 = circuit.get(i);
        int i2 = circuit.get((i + 1) % n);
        int j1 = circuit.get(j);
        int j2 = circuit.get((j + 1) % n);
        
        double longueurAvant = matriceDistances[i1][i2] + matriceDistances[j1][j2];
        double longueurApres = matriceDistances[i1][j1] + matriceDistances[i2][j2];
        
        return longueurApres - longueurAvant;
    }
    
    /**
     * Inverse l'ordre des villes entre deux positions
     */
    private void inverserSegment(List<Integer> circuit, int start, int end) {
        while (start < end) {
            int temp = circuit.get(start);
            circuit.set(start, circuit.get(end));
            circuit.set(end, temp);
            start++;
            end--;
        }
    }
    
    /**
     * Calcule la longueur totale d'un circuit (somme des distances)
     */
    private double calculerLongueurCircuit(List<Integer> circuit) {
        double longueur = 0;
        
        for (int i = 0; i < circuit.size(); i++) {
            int ville1 = circuit.get(i);
            int ville2 = circuit.get((i + 1) % circuit.size());
            longueur += matriceDistances[ville1][ville2];
        }
        
        return longueur;
    }
    
    /**
     * Retourne le circuit optimal trouvé.
     * 
     * @return Le circuit complet avec retour au point de départ
     */
    public Villes getCircuit() {
        if (meilleurCircuit == null || meilleurCircuit.isEmpty()) {
            return new Villes();
        }
        
        List<Ville> circuit = new ArrayList<>(meilleurCircuit.size() + 1);
        
        for (Integer index : meilleurCircuit) {
            circuit.add(villes.get(index));
        }
        
        if (!circuit.isEmpty()) {
            circuit.add(circuit.get(0));
        }
        
        return new Villes(circuit);
    }
    
    /**
     * Retourne la distance totale du circuit optimal.
     * 
     * @return La distance totale (km pour 3D, unités arbitraires pour 2D)
     */
    public double getDistanceTotale() {
        if (meilleurCircuit == null || meilleurCircuit.isEmpty()) {
            return 0;
        }
        return meilleureFitness > EPSILON ? 1.0 / meilleureFitness : Double.MAX_VALUE;
    }
    
    /**
     * Retourne le temps d'exécution de l'algorithme.
     * 
     * @return Le temps en millisecondes
     */
    public long getTempsExecution() {
        return tempsExecution;
    }
    
    /**
     * Retourne le nombre de villes du problème.
     * 
     * @return Le nombre de villes
     */
    public int getNombreVilles() {
        return villes.size();
    }
    
    @Override
    public String toString() {
        return "AlgoGenetiqueHybride : avec " + getNombreVilles() + " villes, distance totale = " + 
               getDistanceTotale() + ", temps d'exécution = " + getTempsExecution() + " ms";
    }
    
    /**
     * Évalue la population en parallèle (Principe de l'algorithme génétique).
     */
    private void evaluerPopulationParallele(ExecutorService executor) {
        double[] nouvelleFitness = new double[taillePopulation];
        List<Future<?>> evalFutures = new ArrayList<>();
        
        for (int i = 0; i < taillePopulation; i++) {
            final int index = i;
            evalFutures.add(executor.submit(() -> {
                double longueur = calculerLongueurCircuit(population.get(index));
                nouvelleFitness[index] = calculerFitness(longueur);
            }));
        }
        
        boolean evaluationComplete = true;
        for (Future<?> future : evalFutures) {
            try {
                future.get();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                LOGGER.log(Level.WARNING, "Interruption pendant l'évaluation parallèle", e);
                evaluationComplete = false;
                break;
            } catch (Exception e) {
                LOGGER.log(Level.WARNING, "Erreur pendant l'évaluation parallèle", e);
                evaluationComplete = false;
                break;
            }
        }
        
        if (evaluationComplete) {
            fitness = nouvelleFitness;
            mettreAJourMeilleurCircuit();
        } else {
            evaluerPopulation();
        }
    }
}