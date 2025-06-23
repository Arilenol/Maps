package fr.sae.app.utils;
import java.util.ArrayList;
import java.util.List;

import fr.sae.app.EucUtils;
import fr.sae.app.GeoUtils;
import fr.sae.app.TableauVilles;
import fr.sae.app.Ville;
import fr.sae.app.Ville2D;
import fr.sae.app.Ville3D;
import fr.sae.app.Villes;


/**
 * Algorithme d'insertion pour résoudre le problème du voyageur de commerce (TSP).
 * <p>
 * Cette classe construit un circuit qui passe par toutes les villes une seule fois
 * et revient au point de départ, en essayant de minimiser la distance totale parcourue.
 * L'algorithme fonctionne en insérant les villes une par une à la position optimale.
 */
public class AlgoInsert {

    private static final String ALGORITHME_DESCRIPTION =
      "Algorithme par Insert : avec %s villes pour une distance totale de %s Et un temps d'execution de %s ms";

    private List<Integer> ordre;
    private double distanceTotale;
    private final List<Ville> villes = new ArrayList<>();
    private int meilleurDepart;
    private double[][] matriceDistances;
    private long tempsExecution; // Temps d'exécution en millisecondes

    /**
     * Crée un algorithme d'insertion et calcule le circuit.
     * 
     * @param tableauVilles Tableau contenant les villes à visiter
     */
    public AlgoInsert(TableauVilles tableauVilles) {
        this.villes.addAll(tableauVilles.getTableauVille());

        if (villes.isEmpty()) {
            ordre = new ArrayList<>();
            distanceTotale = 0.0;
            tempsExecution = 0;
            return;
        }

        long debut = System.currentTimeMillis();
        
        precalculerMatriceDistances();
        genererMeilleurCircuit();
        
        long fin = System.currentTimeMillis();
        this.tempsExecution = fin - debut;
    }
    
    public int getMeilleurDepart() {
      return meilleurDepart;
    }

    /**
     * Calcule les distances entre toutes les paires de villes et les stocke dans une matrice.
     */
    private void precalculerMatriceDistances() {
        int nbVilles = villes.size();
        matriceDistances = new double[nbVilles][nbVilles];

        for (int i = 0; i < nbVilles; i++) {
            matriceDistances[i][i] = 0.0;

            for (int j = i + 1; j < nbVilles; j++) {
                Ville ville1 = villes.get(i);
                Ville ville2 = villes.get(j);

                double distance;
                switch (ville1) {
                  case Ville2D v1 when ville2 instanceof Ville2D v2 -> distance = EucUtils.distanceEntreDeuxPoints(v1, v2);
                  
                  case Ville3D v1 when ville2 instanceof Ville3D v2 -> distance = GeoUtils.distanceEntreVilles(v1, v2);
                  
                  default -> throw new IllegalArgumentException("Types de villes incompatibles");
                }

                matriceDistances[i][j] = distance;
                matriceDistances[j][i] = distance;
            }
        }
    }

    /**
     * Cherche le meilleur circuit en testant différents points de départ.
     * Pour les grands ensembles de villes, seul un sous-ensemble des points de départ est testé. 
     * Le sous-ensemble permet d'améliorer les performances du calcul.
     */
    public void genererMeilleurCircuit() {
        double meilleurDistance = Double.MAX_VALUE;
        List<Integer> meilleurOrdre = null;

        int nbPointsTest = villes.size() > 100 ? 20 : villes.size();
        int pasTest = villes.size() / Math.max(1, nbPointsTest);
        
        for (int i = 0; i < villes.size(); i += Math.max(1, pasTest)) {
            List<Integer> ordreActuel = new ArrayList<>();
            double distanceActuelle = genererCircuitParInsertion(i, ordreActuel);

            if (distanceActuelle < meilleurDistance) {
                meilleurDistance = distanceActuelle;
                meilleurOrdre = new ArrayList<>(ordreActuel);
                meilleurDepart = villes.get(i).getId();
            }
        }

        this.ordre = meilleurOrdre;
        this.distanceTotale = meilleurDistance;
    }

    /**
     * Génère un circuit avec  l'algorithme d'insertion.
     
     * L'algorithme commence par le point de départ, ajoute le point le plus proche,
     * puis insère les autres villes une par une à la position optimale.
     *
     * @param indexDepart Indice de la ville de départ
     * @param ordreResultat Liste qui sera remplie avec l'ordre des villes dans le circuit
     * @return Distance totale du circuit
     */
    private double genererCircuitParInsertion(int indexDepart, List<Integer> ordreResultat) {
        ordreResultat.clear();
        ordreResultat.add(indexDepart);

        int indexPlusProche = trouverVilleLaPlusProche(indexDepart, ordreResultat);
        if (indexPlusProche != -1) {
            ordreResultat.add(indexPlusProche);
        }

        List<Integer> autresVilles = new ArrayList<>();
        for (int i = 0; i < villes.size(); i++) {
            if (i != indexDepart && (ordreResultat.size() < 2 || i != indexPlusProche)) {
                autresVilles.add(i);
            }
        }
        
        trierParIdCroissant(autresVilles);

        for (int indexVille : autresVilles) {
            insererVilleOptimale(indexVille, ordreResultat);
        }

        return calculerDistanceTotale(ordreResultat);
    }

    /**
     * Trie une liste d'indices de villes par ordre croissant de leur ID.
     * 
     * @param indices Liste d'indices
     */
    private void trierParIdCroissant(List<Integer> indices) {
        indices.sort((index1, index2) -> 
            Integer.compare(villes.get(index1).getId(), villes.get(index2).getId()));
    }

    /**
     * Trouve la ville la plus proche d'une ville donnée parmi celles qui ne sont pas
     * encore dans le circuit.
     * 
     * @param indexVille Indice de la ville de référence
     * @param circuit Circuit en cours de génération (liste des indices des villes déjà ajoutées)
     * @return Indice de la ville la plus proche, ou -1 si toutes les villes sont déjà ajoutées
     */
    private int trouverVilleLaPlusProche(int indexVille, List<Integer> circuit) {
        int indexPlusProche = -1;
        double distanceMin = Double.MAX_VALUE;

        for (int i = 0; i < villes.size(); i++) {
            if (!circuit.contains(i)) {
                double distance = matriceDistances[indexVille][i];

                if (distance < distanceMin) {
                    distanceMin = distance;
                    indexPlusProche = i;
                }
            }
        }

        return indexPlusProche;
    }

    /**
     * Insère une ville dans le circuit qui minimise le coût d'insertion.
     * Pour chaque arête du circuit, on calcule le coût d'insertion, qui est la différence entre
     * la nouvelle distance et l'ancienne distance.
     * 
     * @param indexVille Indice de la ville à insérer
     * @param circuit Circuit en cours de construction (sera modifié)
     */
    private void insererVilleOptimale(int indexVille, List<Integer> circuit) {
        int meilleurePosition = 0;
        double meilleurCout = Double.MAX_VALUE;

        for (int i = 0; i < circuit.size(); i++) {
            int villePrecedente = circuit.get(i);
            int villeSuivante = circuit.get((i + 1) % circuit.size());

            double distanceActuelle = matriceDistances[villePrecedente][villeSuivante];
            double nouvelleDistance = matriceDistances[villePrecedente][indexVille] +
                    matriceDistances[indexVille][villeSuivante];
            double coutInsertion = nouvelleDistance - distanceActuelle;

            if (coutInsertion < meilleurCout) {
                meilleurCout = coutInsertion;
                meilleurePosition = i + 1;
            }
        }

        circuit.add(meilleurePosition, indexVille);
    }

    /**
     * Calcule la distance totale d'un circuit.
     * 
     * @param circuit Liste des indices des villes dans l'ordre du circuit
     * @return Distance totale du circuit
     */
    private double calculerDistanceTotale(List<Integer> circuit) {
        double distance = 0.0;

        if (circuit.size() > 1) {
            for (int i = 0; i < circuit.size(); i++) {
              int villeActuelle = circuit.get(i);
              int villeSuivante = circuit.get((i + 1) % circuit.size());
              distance += matriceDistances[villeActuelle][villeSuivante];
            }
        }

        return distance;
    }

    /**
     * Obtient la liste des villes dans l'ordre du circuit trouvé.
     * La ville de départ est ajoutée à la fin pour représenter explicitement le cycle hamiltonien complet.
     * 
     * @return Liste des villes dans l'ordre du circuit, ou liste vide si aucun circuit n'a été trouvé
     */
    public Villes getCircuit() {
        if (ordre == null || ordre.isEmpty()) {
            return new Villes();
        }

        List<Ville> circuit = new ArrayList<>();
        for (Integer index : ordre) {
            circuit.add(villes.get(index));
        }
        
        // Ajouter la ville de départ à la fin pour représenter le cycle complet
        if (!circuit.isEmpty()) {
            circuit.add(circuit.get(0));
        }

        return new Villes(circuit);
    }

    
    /**
     * Obtient la distance totale du circuit trouvé.
     * 
     * @return Distance totale du circuit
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
        return String.format(ALGORITHME_DESCRIPTION, getNombreVilles(), getDistanceTotale(), getTempsExecution());
    }

}
