package fr.sae.app.utils;


import java.util.ArrayList;
import java.util.Random;

import fr.sae.app.Ville2D;
import fr.sae.app.Ville3D;


public class CoordoneesAleatoires {

    private static final Random random = new Random();

    /**
     * Renvoie un point dont les coordonnées sont sur un plan euclidien
     * 
     * @author Romain DC
     * @param tab TableauVilles La liste des points pour avoir un id différent
     * @return nouv un point de coordonnées aléatoires
     */
    private static Ville2D CoordoneesAleatoires2D(ArrayList<Ville2D> tab) {
        double randomX = random.nextDouble() * 150;
        double randomY = random.nextDouble() * 150;
        
        // Utiliser l'ID comme taille de la liste + 1 pour éviter les doublons
        Ville2D nouv = new Ville2D(tab.size() + 1, randomX, randomY);
        return nouv;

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
    public static Ville3D CoordoneesAleatoires3D(ArrayList<Ville3D> tab,
                                                 int latitudeMin, int latitudeMax,
                                                 int longitudeMin, int longitudeMax) {
        double randomLat = (latitudeMin + Math.random() * (latitudeMax - latitudeMin)) / 100.0;
        double randomLong = (longitudeMin + Math.random() * (longitudeMax - longitudeMin)) / 100.0;
        return new Ville3D(tab.size(), randomLat, randomLong);
    }

    public static ArrayList<Ville2D> CoordoneesAleatoires2DListe(ArrayList<Ville2D> tab, int nb_lieux) {

        for (int i = 0; i < nb_lieux; i++) {
            tab.add(CoordoneesAleatoires2D(tab));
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
    private static Ville2D CoordoneesAleatoires2DLimites(ArrayList<Ville2D> tab, 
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
        Ville2D nouv = new Ville2D(tab.size() + 1, randomX, randomY);
        return nouv;
    }

    /**
     * Génère une liste de points aléatoires dans les limites spécifiées
     * 
     * @param tab Liste des points existants
     * @param nb_lieux Nombre de points à générer
     * @param xMin Limite minimale pour l'axe X
     * @param xMax Limite maximale pour l'axe X
     * @param yMin Limite minimale pour l'axe Y
     * @param yMax Limite maximale pour l'axe Y
     * @return La liste mise à jour avec les nouveaux points
     */
    public static ArrayList<Ville2D> CoordoneesAleatoires2DListeLimites(ArrayList<Ville2D> tab, int nb_lieux,
                                                                      double xMin, double xMax, 
                                                                      double yMin, double yMax) {
        for (int i = 0; i < nb_lieux; i++) {
            tab.add(CoordoneesAleatoires2DLimites(tab, xMin, xMax, yMin, yMax));
        }
        return tab;
    }

}
