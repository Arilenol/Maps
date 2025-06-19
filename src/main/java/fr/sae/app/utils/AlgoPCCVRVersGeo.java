package fr.sae.app.utils;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import fr.sae.app.GeoUtils;
import fr.sae.app.Ville3D;

/**
 *
 * @author romai
 */
public class AlgoPCCVRVersGeo {

    private List<Ville3D> listePoints;

    public AlgoPCCVRVersGeo(List<Ville3D> listePoints) {
        this.listePoints = listePoints;

    }

    /**
     * Renvoie un tableau contenant la liste des villes triées selon un algorithme en cercle
     * 
     * @author Romain DC
     * @param listePointsRecherche List<Ville3D> La liste des points dans un plan euclidien
     * @param pointDepart Ville3D le point de départ pour le parcours 
     * @return tab Object[] contient le chemin à l'indice 0 et sa distance à l'indice 1
     */
    public static Object[] fonction_plus_court_chemin_point_depart(Ville3D pointDepart, List<Ville3D> listePointsRecherche) {

        List<Ville3D> listeLieuxTries = new ArrayList<>();
        Stack<Ville3D> pileLieuxTries = new Stack<>();
        Ville3D pointPlusLoin = null;
        double distanceTotale = 0;

        Object[] temp = new Object[2];

        listeLieuxTries.add(pointDepart);
        pileLieuxTries.add(pointDepart);
        listePointsRecherche.remove(pointDepart);

        if (listePointsRecherche.size() % 2 != 0) {
            pointPlusLoin = GeoUtils.pointPlusLoin(pointDepart, listePointsRecherche);
            listePointsRecherche.remove(pointPlusLoin);
        }

        int var = listePointsRecherche.size() / 2;

        for (int i = 0; i < var; i++) {
            temp = GeoUtils.pointPlusProche(listeLieuxTries.get(i), listePointsRecherche);
            listeLieuxTries.add((Ville3D) temp[0]);
            distanceTotale += (double) temp[1];
            listePointsRecherche.remove((Ville3D) temp[0]);

            temp = GeoUtils.pointPlusProche(pileLieuxTries.peek(), listePointsRecherche);
            pileLieuxTries.push((Ville3D) temp[0]);
            distanceTotale += (double) temp[1];
            listePointsRecherche.remove((Ville3D) temp[0]);

        }

        if (pointPlusLoin != null) {
            listeLieuxTries.add(pointPlusLoin);
        }

        while (!pileLieuxTries.isEmpty()) {
            listeLieuxTries.add(pileLieuxTries.pop());
        }

        distanceTotale += GeoUtils.convertirVers3D(listeLieuxTries.get(listeLieuxTries.size() - 2),
                pointDepart);

        temp[0] = listeLieuxTries;
        temp[1] = Math.round(distanceTotale * 100.0) / 100.0;


        return temp;
    }

 /**
     * Renvoie un tableau contenant la liste des villes triées selon un algorithme en cercle combiné avec le glouton pour un résultat plus court
     * 
     * @author Romain DC
     * @param listePointsRecherche List<Ville3D> La liste des points dans un plan euclidien
     * @return tab Object[] contient le chemin à l'indice 0 et sa distance à l'indice 1
     */   
public static Object[] fonction_plus_court_chemin_glouton(List<Ville3D> listePointsRecherche) {
    long t5 = System.nanoTime();

    Object[] parcours_mini = new Object[2];
    parcours_mini[0] = null;
    parcours_mini[1] = Double.MAX_VALUE;

    for (int i = 0; i < listePointsRecherche.size(); i++) {
        Ville3D pointDepart = listePointsRecherche.get(i);
        List<Ville3D> copieListe = new ArrayList<>(listePointsRecherche);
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
        for (Ville3D listePoint : listePoints) {
            res.append(listePoint);

        }
        return res.toString();
    }

}
