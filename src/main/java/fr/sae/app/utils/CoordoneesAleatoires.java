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
        double randomx = random.nextDouble() * 150;
        double randomy = random.nextDouble() * 150;
        
        // Utiliser l'ID comme taille de la liste + 1 pour éviter les doublons
        Ville2D nouv = new Ville2D(tab.size() + 1, randomx, randomy);
        return nouv;

    }

    /**
     * Renvoie un point dont les coordonnées sont dans les alentours de Lyon
     * 
     * @author Romain DC
     * @param tab TableauVilles La liste des points pour avoir un id différent
     * @return nouv un point de coordonnées aléatoires
     */
    public static Ville3D CoordoneesAleatoires3D(ArrayList<Ville3D> tab, int latitude_min, int latitude_max,
            int longitude_min, int longitude_max) {
        int rangeLtt = (latitude_max - latitude_min) + 1;
        int rangeLong = (longitude_max - longitude_min) + 1;
        double randomx = (double) ((rangeLong * Math.random() + 4569)) / 100;
        double randomy = (double) ((rangeLtt * Math.random() + 479)) / 100;
        Ville3D nouv = new Ville3D(tab.size(), randomx, randomy);
        return nouv;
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
        double randomx = xMin + random.nextDouble() * (xMax - xMin);
        double randomy = yMin + random.nextDouble() * (yMax - yMin);
        
        // Utiliser l'ID comme taille de la liste + 1 pour éviter les doublons
        Ville2D nouv = new Ville2D(tab.size() + 1, randomx, randomy);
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
