package fr.sae.app.utils;


import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import fr.sae.app.Ville2D;
import fr.sae.app.Ville3D;


public class CoordoneesAleatoires {
	
	private CoordoneesAleatoires() {
		//ne rien faire ici
	}

    private static final Random random = new Random();

    /**
     * Renvoie un point dont les coordonnées sont sur un plan euclidien
     * @param tab TableauVilles La liste des points pour avoir un id différent
     * @return nouv un point de coordonnées aléatoires
     */
    private static Ville2D coordoneesAleatoires2D(ArrayList<Ville2D> tab) {
        double randomX = random.nextDouble() * 150;
        double randomY = random.nextDouble() * 150;
        
        // Utiliser l'ID comme taille de la liste + 1 pour éviter les doublons
        return new Ville2D(tab.size() + 1, randomX , randomY);

    }

   /**
     * Renvoie un point dont les coordonnées sont dans un intervalle géographique
     * 
     * @param tab           liste des points pour avoir un id unique
     * @param latitudeMin  borne minimale de latitude (entier, ex : 4500 pour 45.00)
     * @param latitudeMax  borne maximale de latitude
     * @param longitudeMin borne minimale de longitude
     * @param longitudeMax borne maximale de longitude
     * @return un point de coordonnées GPS aléatoires
     */
    public static Ville3D coordoneesAleatoires3D(List<Ville3D> tab,
                                                 int latitudeMin, int latitudeMax,
                                                 int longitudeMin, int longitudeMax) {
        double randomLat = (latitudeMin + Math.random() * (latitudeMax - latitudeMin)) / 100.0;
        double randomLong = (longitudeMin + Math.random() * (longitudeMax - longitudeMin)) / 100.0;
        return new Ville3D(tab.size(), (Math.round(randomLat*100.0))/100.0, (Math.round(randomLong*100.0))/100.0);
    }

    public static List<Ville2D> coordoneesAleatoires2DListe(List<Ville2D> tab, int nbLieux) {

        for (int i = 0; i < nbLieux; i++) {
            tab.add(coordoneesAleatoires2D((ArrayList<Ville2D>) tab));
        }
        return tab;
    }

    /**
     * Renvoie un point dont les coordonnées sont sur un plan euclidien,
     * dans les limites spécifiées
     * 
     * @param tab Liste des points existants
     * @param xMin Limite minimale pour l'axe X
     * @param xMax Limite maximale pour l'axe X
     * @param yMin Limite minimale pour l'axe Y
     * @param yMax Limite maximale pour l'axe Y
     * @return Un nouveau point avec des coordonnées aléatoires dans les limites spécifiées
     */
    private static Ville2D coordoneesAleatoires2DLimites(ArrayList<Ville2D> tab, 
                                                         double xMin, double xMax, 
                                                         double yMin, double yMax) {
        // Vérifier que les limites sont valides
        if (xMax <= xMin || yMax <= yMin) {
            throw new IllegalArgumentException("Les limites max doivent être supérieures aux limites min");
        }
        
        // Générer des coordonnées aléatoires dans les limites spécifiées
        double randomX = xMin + random.nextDouble() * (xMax - xMin);
        double randomY = yMin + random.nextDouble() * (yMax - yMin);
        
        // Utiliser l'ID comme taille de la liste + 1 pour éviter les doublons
        return new Ville2D(tab.size() + 1, Math.round(randomX),Math.round( randomY));
    }

    /**
     * Génère une liste de points aléatoires dans les limites spécifiées
     * 
     * @param tab Liste des points existants
     * @param nbLieux Nombre de points à générer
     * @param xMin Limite minimale pour l'axe X
     * @param xMax Limite maximale pour l'axe X
     * @param yMin Limite minimale pour l'axe Y
     * @param yMax Limite maximale pour l'axe Y
     * @return La liste mise à jour avec les nouveaux points
     */
    public static List<Ville2D> coordoneesAleatoires2DListeLimites(List<Ville2D> tab, int nbLieux,
                                                                      double xMin, double xMax, 
                                                                      double yMin, double yMax) {
        for (int i = 0; i < nbLieux; i++) {
            tab.add(coordoneesAleatoires2DLimites((ArrayList<Ville2D>) tab, xMin, xMax, yMin, yMax));
        }
        return tab;
    }

}
