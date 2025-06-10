package fr.sae.app.Utils;

import java.util.ArrayList;
import java.util.List;
import fr.sae.app.Ville2D;

public class Main {
    public static void main(String[] args) {
        // Initialisation des points du trapèze
        List<Ville2D> lieux = new ArrayList<>();
        lieux.add(new Ville2D(0, 0.0, 5.0)); // A
        lieux.add(new Ville2D(1, 6.0, 5.0)); // B
        lieux.add(new Ville2D(2, 5.0, 0.0)); // C
        lieux.add(new Ville2D(3, 1.0, 0.0)); // D
        lieux.add(new Ville2D(4, 3.0, 2.5)); // E (centre)

        List<Ville2D> copiePoints = new ArrayList<>(lieux);
        // Appel de l'algorithme glouton
        Object[] resultat = AlgoGlouton.FctAlgoGlouton(lieux);
        Object[] resultat2 = AlgoPCCVR.fonction_plus_court_chemin(copiePoints.get(1), new ArrayList<>(copiePoints));


        // Extraction des résultats
        @SuppressWarnings("unchecked")
        List<Ville2D> chemin = (List<Ville2D>) resultat[0];
        double distance = (double) resultat[1];

        // Affichage
        System.out.println("Chemin trouvé :");
        for (Ville2D v : chemin) {
            System.out.println(v);
        }
        System.out.println("Distance totale : " + distance);

        // Extraction des résultats
        @SuppressWarnings("unchecked")
        List<Ville2D> chemin2 = (List<Ville2D>) resultat2[0];
        double distance2 = (double) resultat2[1];

        // Affichage
        System.out.println("Chemin trouvé :");
        for (Ville2D v : chemin2) {
            System.out.println(v);
        }
        System.out.println("Distance totale : " + distance2);
    }
}
