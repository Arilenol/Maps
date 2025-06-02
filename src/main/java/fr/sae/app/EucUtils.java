package fr.sae.app;

import java.util.List;

public class EucUtils {
    /**
     * Calcule la distance entre deux villes sur un plan euclidien
     * 
     * @author Romain DC
     * @param v1 Ville2D La première ville
     * @param v2 Ville2D La deuxième ville
     * @return La distance entre les deux villes
     */

    public static double distance_entre_deux_points(Ville2D v1, Ville2D v2) {
        double dx = v1.getX() - v2.getX();
        double dy = v1.getY() - v2.getY();
        return Math.sqrt((dx * dx) + (dy * dy));
    }


     /**
     * Renvoie le point le plus proche d'un point donné en paramètre
     * 
     * @author Romain DC
     * @param pointDepart Ville2D La ville dont on cherche le point le plus proche
     * @param listePointsRecherche List<Ville2D> La liste des villes dans laquelle on cherche
     * @return tab[0] ville la plus proche et tab[1] la distance entre le pointDepart et la ville la plus proche
     */

    public static Object[] pointPlusProche(Ville2D pointDepart, List<Ville2D> listePointsRecherche) {
        Object[] tab = new Object[2];
        double distanceMini;
        tab[0] = listePointsRecherche.get(0);
        tab[1] = EucUtils.distance_entre_deux_points(pointDepart, listePointsRecherche.get(0));

        for (int i = 1; i < listePointsRecherche.size(); i++) {
            double distance = EucUtils.distance_entre_deux_points(pointDepart, listePointsRecherche.get(i));
            if (distance < (double) tab[1]) {
                tab[0] = listePointsRecherche.get(i);
                tab[1] = distance;
            }

        }
        return tab;

    }

     /**
     * Renvoie le point le plus loin d'un point donné en paramètre
     * 
     * @author Romain DC
     * @param pointDepart Ville2D La ville dont on cherche le point le plus proche
     * @param listePointsRecherche List<Ville2D> La liste des villes dans laquelle on cherche
     * @return tab[0] ville la plus proche et tab[1] la distance entre le pointDepart et la ville la plus proche
     */
    
    public static Ville2D pointPlusLoin(Ville2D pointDepart, List<Ville2D> listePointsRecherche) {
        Ville2D pointPlusLoin = listePointsRecherche.get(0);
        double distanceMax;
        distanceMax = EucUtils.distance_entre_deux_points(pointDepart, listePointsRecherche.get(0));

        for (int i = 1; i < listePointsRecherche.size(); i++) {
            double distance = EucUtils.distance_entre_deux_points(pointDepart, listePointsRecherche.get(i));
            if (distance > distanceMax) {
                pointPlusLoin = listePointsRecherche.get(i);
                distanceMax = distance;
            }

        }
        return pointPlusLoin;

    }

}
