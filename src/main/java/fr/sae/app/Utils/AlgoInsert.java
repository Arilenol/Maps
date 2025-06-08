package fr.sae.app;
import java.util.ArrayList;
import java.util.List;

public class AlgoInsert {
    private List<Integer> ordre;
    private double distanceTotale;
    private List<? extends Ville> villes;
    private int meilleurDepart;
    private double[][] matriceDistances;

    public AlgoInsert(TableauVilles tableauVilles) {
        this.villes = tableauVilles.getTableauVille();

        if (villes.isEmpty()) {
            ordre = new ArrayList<>();
            distanceTotale = 0.0;
            return;
        }

        precalculerMatriceDistances();
        genererMeilleurCircuit();
    }

    private void precalculerMatriceDistances() {
        int nbVilles = villes.size();
        matriceDistances = new double[nbVilles][nbVilles];

        for (int i = 0; i < nbVilles; i++) {
            matriceDistances[i][i] = 0.0;

            for (int j = i + 1; j < nbVilles; j++) {
                Ville ville1 = villes.get(i);
                Ville ville2 = villes.get(j);

                double distance;
                if (ville1 instanceof Ville2D && ville2 instanceof Ville2D) {
                    distance = EucUtils.distanceEntreDeuxPoints((Ville2D)ville1, (Ville2D)ville2);
                } else if (ville1 instanceof Ville3D && ville2 instanceof Ville3D) {
                    distance = GeoUtils.convertirVers3D((Ville3D)ville1, (Ville3D)ville2);
                } else {
                    throw new IllegalArgumentException("Types de villes incompatibles");
                }

                matriceDistances[i][j] = distance;
                matriceDistances[j][i] = distance;
            }
        }
    }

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

    private void trierParIdCroissant(List<Integer> indices) {
        indices.sort((index1, index2) -> 
            Integer.compare(villes.get(index1).getId(), villes.get(index2).getId()));
    }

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

    private double calculerDistanceTotale(List<Integer> circuit) {
        double distance = 0.0;

        if (circuit.size() <= 1) {
            return distance;
        }

        for (int i = 0; i < circuit.size(); i++) {
            int villeActuelle = circuit.get(i);
            int villeSuivante = circuit.get((i + 1) % circuit.size());
            distance += matriceDistances[villeActuelle][villeSuivante];
        }

        return distance;
    }

    public List<Ville> getCircuit() {
        if (ordre == null || ordre.isEmpty()) {
            return new ArrayList<>();
        }

        List<Ville> circuit = new ArrayList<>();
        for (Integer index : ordre) {
            circuit.add(villes.get(index));
        }

        return circuit;
    }

    public double getDistanceTotale() {
        return distanceTotale;
    }
}
