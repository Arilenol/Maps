package fr.sae.app.utils;

import fr.sae.app.TableauVilles;
import java.util.ArrayList;
import java.util.List;
import fr.sae.app.Ville3D;

public class Main {
    public static void main(String[] args) {

        List<Ville3D> lieux = new ArrayList<>();
        lieux.add(new Ville3D(0, 45.7312, 4.8437));
        lieux.add(new Ville3D(1, 45.7548, 4.8211));
        lieux.add(new Ville3D(2, 45.7723, 4.8715));
        lieux.add(new Ville3D(3, 45.7205, 4.8039));
        lieux.add(new Ville3D(4, 45.7410, 4.8572));
        lieux.add(new Ville3D(5, 45.7654, 4.8810));
        lieux.add(new Ville3D(6, 45.7438, 4.8319));
        lieux.add(new Ville3D(7, 45.7593, 4.8064));
        lieux.add(new Ville3D(8, 45.7052, 4.8127));
        lieux.add(new Ville3D(9, 45.7781, 4.8254));
        lieux.add(new Ville3D(10, 45.7425, 4.8932));
        lieux.add(new Ville3D(11, 45.7688, 4.8489));
        lieux.add(new Ville3D(12, 45.7516, 4.8382));
        lieux.add(new Ville3D(13, 45.7239, 4.8587));
        lieux.add(new Ville3D(14, 45.7690, 4.8743));
        lieux.add(new Ville3D(15, 45.7314, 4.8210));
        lieux.add(new Ville3D(16, 45.7802, 4.8559));
        lieux.add(new Ville3D(17, 45.7557, 4.8868));
        lieux.add(new Ville3D(18, 45.7419, 4.8664));
        lieux.add(new Ville3D(19, 45.7665, 4.8123));

        List<Ville3D> copiePoints = new ArrayList<>(lieux);
        // Appel de l'algorithme glouton
        Object[] resultat = AlgoGloutonVersGeo.FctAlgoGlouton(lieux);
        Object[] resultat2 = AlgoPCCVRVersGeo.fonction_plus_court_chemin_point_depart(copiePoints.get(0),
                new ArrayList<>(copiePoints));
        Object[] resultat3 = AlgoPCCVRVersGeo.fonction_plus_court_chemin_glouton(new ArrayList<>(copiePoints));

        // Extraction des résultats
        @SuppressWarnings("unchecked")
        List<Ville3D> chemin = (List<Ville3D>) resultat[0];
        double distance = (double) resultat[1];

        // Affichage
        System.out.println("Chemin trouvé :");
        for (Ville3D v : chemin) {
            System.out.println(v);
        }
        System.out.println("Distance totale version algo glouton: " + distance);
        System.out.println(" ");

        // Extraction des résultats
        @SuppressWarnings("unchecked")
        List<Ville3D> chemin2 = (List<Ville3D>) resultat2[0];
        double distance2 = (double) resultat2[1];

        // Affichage
        System.out.println("Chemin trouvé :");
        for (Ville3D v : chemin2) {
            System.out.println(v);
        }
        System.out.println("Distance totale version PCCVR en partant de 0 : " +
                distance2);
        System.out.println("");

        // Extraction des résultats
        @SuppressWarnings("unchecked")
        List<Ville3D> chemin3 = (List<Ville3D>) resultat3[0];
        double distance3 = (double) resultat3[1];

        // Affichage
        System.out.println("Chemin trouvé :");
        for (Ville3D v : chemin3) {
            System.out.println(v);
        }
        System.out.println("Distance totale version glouton du PCCVR: " + distance3);
        System.out.println(" ");

    }
}
