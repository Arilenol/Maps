package fr.sae.app.utils;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

import fr.sae.app.EucUtils;
import fr.sae.app.Ville2D;

/**
 *
 * @author romai
 */
public class AlgoPCCVRVersEuc {

    private List<Ville2D> listePoints;

    public AlgoPCCVRVersEuc(List<Ville2D> listePoints) {
        this.listePoints = listePoints;

    }

    /**
     * Renvoie un tableau contenant la liste des villes triées selon un algorithme en cercle
     * 
     * @author Romain DC
     * @param listePointsRecherche List<Ville2D> La liste des points dans un plan euclidien
     * @param pointDepart Ville2D le point de départ pour le parcours 
     * @return tab Object[] contient le chemin à l'indice 0 et sa distance à l'indice 1
     */
    public static Object[] fonction_plus_court_chemin_point_depart(Ville2D pointDepart, List<Ville2D> listePointsRecherche) {
        

        List<Ville2D> listeLieuxTries = new ArrayList<>();
        Stack<Ville2D> pileLieuxTries = new Stack<>();
        Ville2D pointPlusLoin = null;
        double distanceTotale = 0;

        Object[] temp = new Object[2];

        listeLieuxTries.add(pointDepart);
        pileLieuxTries.add(pointDepart);
        listePointsRecherche.remove(pointDepart);

        if (listePointsRecherche.size() % 2 != 0) {
            pointPlusLoin = EucUtils.pointPlusLoin(pointDepart, listePointsRecherche);
            listePointsRecherche.remove(pointPlusLoin);
        }

        int var = listePointsRecherche.size() / 2;

        for (int i = 0; i < var; i++) {
            temp = EucUtils.pointPlusProche(listeLieuxTries.get(i), listePointsRecherche);
            listeLieuxTries.add((Ville2D) temp[0]);
            distanceTotale += (double) temp[1];
            listePointsRecherche.remove((Ville2D) temp[0]);

            temp = EucUtils.pointPlusProche(pileLieuxTries.peek(), listePointsRecherche);
            pileLieuxTries.push((Ville2D) temp[0]);
            distanceTotale += (double) temp[1];
            listePointsRecherche.remove((Ville2D) temp[0]);

        }

        if (pointPlusLoin != null) {
            listeLieuxTries.add(pointPlusLoin);
        }

        while (!pileLieuxTries.isEmpty()) {
            listeLieuxTries.add(pileLieuxTries.pop());
        }

        distanceTotale += EucUtils.distanceEntreDeuxPoints(listeLieuxTries.get(listeLieuxTries.size() - 2),
                pointDepart);

        temp[0] =listeLieuxTries;
        temp[1] = Math.round(distanceTotale * 100.0) / 100.0;

        return temp;
    }

 /**
     * Renvoie un tableau contenant la liste des villes triées selon un algorithme en cercle combiné avec le glouton pour un résultat plus court
     * 
     * @author Romain DC
     * @param listePointsRecherche List<Ville2D> La liste des points dans un plan euclidien
     * @return tab Object[] contient le chemin à l'indice 0 et sa distance à l'indice 1
     */   
public static Object[] fonction_plus_court_chemin_glouton(List<Ville2D> listePointsRecherche) {
    long t5 = System.nanoTime();
    Object[] parcours_mini = new Object[3];
    parcours_mini[0] = null;
    parcours_mini[1] = Double.MAX_VALUE;

    for (int i = 0; i < listePointsRecherche.size(); i++) {
        Ville2D pointDepart = listePointsRecherche.get(i);
        List<Ville2D> copieListe = new ArrayList<>(listePointsRecherche);
        Object[] temp = fonction_plus_court_chemin_point_depart(pointDepart, copieListe);

        if ((double) temp[1] < (double) parcours_mini[1]) {
            parcours_mini = temp;
        }
    }

    long t6 = System.nanoTime();
    parcours_mini[3]=t6-t5;

    return parcours_mini;
}


    @Override
    public String toString() {
        StringBuilder res = new StringBuilder();
        for (Ville2D listePoint : listePoints) {
            res.append(listePoint);

        }
        return res.toString();
    }

}
