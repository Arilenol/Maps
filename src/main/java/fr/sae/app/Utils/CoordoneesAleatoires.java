package fr.sae.app.utils;



import fr.sae.app.TableauVilles;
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
    public static Ville2D CoordoneesAleatoires2D(TableauVilles tab) {
        int range = (15000 - 0) + 1;
        double randomx = (double) ((range * Math.random()))/100;
        double randomy = (double) ((range * Math.random()))/100;
        Ville2D nouv = new Ville2D(tab.getTableauVille2D().size(),randomx,randomy);
        return nouv;


    }

       /**
     * Renvoie un point dont les coordonnées sont dans les alentours de Lyon
     * 
     * @author Romain DC
     * @param tab TableauVilles La liste des points pour avoir un id différent
     * @return nouv un point de coordonnées aléatoires
     */
    public static Ville3D CoordoneesAleatoires3D(TableauVilles tab) {
        int rangeLtt = (4580 - 4569) + 1;
        int rangeLong = (490 - 479) + 1;
        double randomx = (double) ((rangeLong *  Math.random()+4569))/100;
        double randomy = (double) ((rangeLtt *  Math.random()+479))/100;
        Ville3D nouv = new Ville3D(tab.getTableauVille3D().size(),randomx,randomy);
        return nouv;

    }

}
