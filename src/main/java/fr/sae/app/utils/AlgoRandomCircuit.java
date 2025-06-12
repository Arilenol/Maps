package fr.sae.app.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import fr.sae.app.EucUtils;
import fr.sae.app.TableauVilles;
import fr.sae.app.Ville;
import fr.sae.app.Ville2D;
import fr.sae.app.Ville3D;


public class AlgoRandomCircuit {
    private TableauVilles tableauVilles;
    private List<Integer> ordreVisite;
    private double distanceTotale;
    private Random random;
    private List<? extends Ville> villes;
    private long tempsExecution; // Temps d'exécution en millisecondes

    /**
     * Crée un nouveau circuit aléatoire à partir d'un tableau de villes.
     *
     * Le constructeur initialise le circuit en utilisant toutes les villes
     * disponibles dans un tableau et génère immédiatement un parcours aléatoire.
     *
     * @param tableauVilles Le tableau contenant les villes à visiter
     */
    public AlgoRandomCircuit(TableauVilles tableauVilles) {
        this.tableauVilles = tableauVilles;
        this.random = new Random();

        // On utilise directement la liste complète des villes
        this.villes = tableauVilles.getTableauVille();

        genererCircuitHamiltonienAleatoire();
    }

    /**
     * Génère un circuit hamiltonien aléatoire.
     *
     * Cette méthode crée une liste d'indices représentant l'ordre de visite
     * des villes, puis mélange cette liste aléatoirement et calcule la distance
     * totale du circuit résultant.
     *
     */
    public void genererCircuitHamiltonienAleatoire() {
        long debut = System.currentTimeMillis();
        
        int nbVilles = villes.size();

        ordreVisite = new ArrayList<>(nbVilles);
        for (int i = 0; i < nbVilles; i++) {
            ordreVisite.add(i);
        }

        melangerIndices();
        calculerDistanceTotale();
        
        long fin = System.currentTimeMillis();
        this.tempsExecution = fin - debut;
    }

    /**
     * Mélange aléatoirement l'ordre de visite des villes.
     *
     * Utilise l'algorithme de Fisher-Yate pour obtenir
     * un aléatoire uniforme des indices des villes.
     *
     */
    private void melangerIndices() {
        int taille = ordreVisite.size();
        for (int i = taille - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);

            int temp = ordreVisite.get(i);
            ordreVisite.set(i, ordreVisite.get(j));
            ordreVisite.set(j, temp);
        }
    }

    /**
     * Calcule la distance totale du circuit hamiltonien.
     *
     * Additionne les distances entre chaque paire de villes dans
     * l'ordre de visite, et aussi la distance de retour de la dernière ville
     * à la première pour compléter le circuit.
     *
     */
    private void calculerDistanceTotale() {
        distanceTotale = 0.0;

        if (ordreVisite.isEmpty()) {
            return;
        }

        for (int i = 0; i < ordreVisite.size() - 1; i++) {
            Ville villeActuelle = villes.get(ordreVisite.get(i));
            Ville villeSuivante = villes.get(ordreVisite.get(i + 1));
            distanceTotale += calculerDistance(villeActuelle, villeSuivante);
        }

        Ville premiereVille = villes.get(ordreVisite.get(0));
        Ville derniereVille = villes.get(ordreVisite.get(ordreVisite.size() - 1));
        distanceTotale += calculerDistance(derniereVille, premiereVille);
    }

    /**
     * Calcule la distance entre deux villes selon leur type.
     *
     * Détermine automatiquement la méthode de calcul appropriée en fonction
     * des types des villes.
     *
     * @param ville1 La première ville
     * @param ville2 La seconde ville
     * @return La distance euclidienne entre les deux villes
     * @throws IllegalArgumentException si les types de villes sont incompatibles
     */
    private double calculerDistance(Ville ville1, Ville ville2) {
        if (ville1 instanceof Ville2D && ville2 instanceof Ville2D) {
            return EucUtils.distanceEntreDeuxPoints((Ville2D) ville1, (Ville2D) ville2);
        } else if (ville1 instanceof Ville3D && ville2 instanceof Ville3D) {
            Ville3D v1 = (Ville3D) ville1;
            Ville3D v2 = (Ville3D) ville2;
            double dx = v1.getLatitude() - v2.getLatitude();
            double dy = v1.getLongitude() - v2.getLongitude();
            return Math.sqrt(dx * dx + dy * dy);
        }
        throw new IllegalArgumentException("Types de villes incompatibles pour le calcul de distance");
    }

    /**
     * Retourne la liste des villes dans l'ordre du circuit.
     * Crée une nouvelle liste contenant les villes dans l'ordre défini par
     * la permutation aléatoire générée.
     *
     * @return Liste des villes dans l'ordre de visite
     */
    public List<Ville> getCircuit() {
        List<Ville> circuit = new ArrayList<>(ordreVisite.size());

        for (Integer index : ordreVisite) {
            circuit.add(villes.get(index));
        }

        return circuit;
    }

    /**
     * Retourne la distance totale du circuit.
     *
     * @return Distance totale du circuit hamiltonien
     */
    public double getDistanceTotale() {
        return distanceTotale;
    }
    
    /**
     * Retourne le temps d'exécution de l'algorithme en millisecondes.
     *
     * @return Temps d'exécution en millisecondes
     */
    public long getTempsExecution() {
        return tempsExecution;
    }
    
    /**
     * Retourne le nombre de villes dans le circuit.
     *
     * @return Nombre de villes
     */
    public int getNombreVilles() {
        return villes.size();
    }

    @Override
    public String toString() {
        return "AlgoRandomCircuit : avec  " + getNombreVilles() + " pour une distance totale - " + getDistanceTotale() +" " +
                "Et un temps d'execution de " + getTempsExecution() + " ms";

    }
}
