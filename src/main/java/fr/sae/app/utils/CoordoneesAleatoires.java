package fr.sae.app.utils;


import java.util.ArrayList;

import fr.sae.app.Ville2D;
import fr.sae.app.Ville3D;


public class CoordoneesAleatoires {

    /**
     * Renvoie un point dont les coordonnées sont sur un plan euclidien
     * 
     * @author Romain DC
     * @param tab TableauVilles La liste des points pour avoir un id différent
     * @return nouv un point de coordonnées aléatoires
     */
    private static Ville2D CoordoneesAleatoires2D(ArrayList<Ville2D> tab) {
        int range = (15000 - 0) + 1;
        double randomx = (double) ((range * Math.random())) / 100;
        double randomy = (double) ((range * Math.random())) / 100;
        Ville2D nouv = new Ville2D(tab.size(), randomx, randomy);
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

    

}
