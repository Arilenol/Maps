package fr.sae.app;

import java.util.List;

public class EucUtils {
	
	private EucUtils() {
		//rien faire ici
	}
    /**
     * Calcule la distance entre deux villes sur un plan euclidien
     * 
     * @author Romain DC
     * @param v1 Ville2D La première ville
     * @param v2 Ville2D La deuxième ville
     * @return La distance entre les deux villes
     */

    public static double distanceEntreDeuxPoints(Ville2D v1, Ville2D v2) {
        double dx = v1.getX() - v2.getX();
        double dy = v1.getY() - v2.getY();
        return Math.sqrt((dx * dx) + (dy * dy));
    }


     /**
     * Renvoie le point le plus proche d'un point donné en paramètre
     * 
     * @author Romain DC
     * @param pointDepart Ville2D La ville dont on cherche le point le plus proche
     * @param listePointsRecherche {@code List<Ville2D>} La liste des villes dans laquelle on cherche
     * @return ville la plus proche et la distance entre le point de départ et la ville la plus proche
     */

    public static DistanceVille pointPlusProche(Ville2D pointDepart, List<Ville2D> listePointsRecherche) {
        Ville2D pointPlusProche = listePointsRecherche.get(0);
        double distanceDepuisPointDepart = EucUtils.distanceEntreDeuxPoints(pointDepart, pointPlusProche);

        for (int i = 1; i < listePointsRecherche.size(); i++) {
            Ville2D point = listePointsRecherche.get(i);
            double distance = EucUtils.distanceEntreDeuxPoints(pointDepart, point);
            if (distance < distanceDepuisPointDepart) {
                pointPlusProche = point;
                distanceDepuisPointDepart = distance;
            }

        }
        return new DistanceVille(pointPlusProche, distanceDepuisPointDepart);
    }

     /**
     * Renvoie le point le plus loin d'un point donné en paramètre
     * 
     * @author Romain DC
     * @param pointDepart Ville2D La ville dont on cherche le point le plus proche
     * @param listePointsRecherche {@code List<Ville2D>}  La liste des villes dans laquelle on cherche
     * @return tab[0] ville la plus proche et tab[1] la distance entre le pointDepart et la ville la plus proche
     */
    
    public static Ville2D pointPlusLoin(Ville2D pointDepart, List<Ville2D> listePointsRecherche) {
        Ville2D pointPlusLoin = listePointsRecherche.get(0);
        double distanceMax;
        distanceMax = EucUtils.distanceEntreDeuxPoints(pointDepart, listePointsRecherche.get(0));

        for (int i = 1; i < listePointsRecherche.size(); i++) {
            double distance = EucUtils.distanceEntreDeuxPoints(pointDepart, listePointsRecherche.get(i));
            if (distance > distanceMax) {
                pointPlusLoin = listePointsRecherche.get(i);
                distanceMax = distance;
            }

        }
        return pointPlusLoin;

    }

}
