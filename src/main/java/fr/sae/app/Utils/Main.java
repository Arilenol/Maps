package fr.sae.app.Utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

import fr.sae.app.EucUtils;
import fr.sae.app.Ville2D;

public class Main {
    public static void main(String[] args) {
        // Initialisation des points du trapèze
        List<Ville2D> lieux = new ArrayList<>();
        lieux.add(new Ville2D(0, 0.0, 5.0));     // A
        lieux.add(new Ville2D(1, 6.0, 5.0));     // B
        lieux.add(new Ville2D(2, 5.0, 0.0));     // C
        lieux.add(new Ville2D(3, 1.0, 0.0));     // D
        lieux.add(new Ville2D(4, 3.0, 2.5));     // E (centre)

        List<Ville2D> copiePoints = new ArrayList<>(lieux);
        // Appel de l'algorithme glouton
        Object[] resultat = FctAlgoGlouton(lieux);
Object[] resultat2 = fonction_plus_court_chemin(copiePoints.get(1),lieux);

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

public static Object[] FctAlgoGlouton(List<Ville2D> listePointsRecherche) {
    Object[] tab = new Object[2]; // [chemin, distanceMin]

    for (int i = 0; i < listePointsRecherche.size(); i++) {
        List<Ville2D> ListeLieux = new ArrayList<>(listePointsRecherche);
        List<Ville2D> cheminTemp = new ArrayList<>();
        double distanceTotale = 0;

        Ville2D pointDepart = ListeLieux.get(i);
        ListeLieux.remove(i);
        cheminTemp.add(pointDepart);

        Ville2D current = pointDepart;

        while (!ListeLieux.isEmpty()) {
            Object[] res = EucUtils.pointPlusProche(current, ListeLieux);
            Ville2D prochain = (Ville2D) res[0];
            double dist = (double) res[1];

            cheminTemp.add(prochain);
            distanceTotale += dist;
            ListeLieux.remove(prochain);
            current = prochain;
        }

        // Retour au départ
        distanceTotale += EucUtils.distance_entre_deux_points(current, pointDepart);
        cheminTemp.add(pointDepart);

        if (tab[0] == null || distanceTotale < (double) tab[1]) {
            tab[0] = cheminTemp;
            tab[1] = distanceTotale;
        }
    }

    return tab;
}


public static Object[] fonction_plus_court_chemin(Ville2D pointDepart, List<Ville2D> listePointsRecherche) {

        List<Ville2D> listeLieuxTries = new ArrayList<>();
        Stack<Ville2D> pileLieuxTries = new Stack<>();
        Ville2D pointPlusLoin = null;
        double distanceTotale = 0;

        Object[] temp = new Object[2];

        listeLieuxTries.add(pointDepart);
        pileLieuxTries.add(pointDepart);
        listePointsRecherche.remove(pointDepart);

        if (listePointsRecherche.size() % 2 != 0) {
            pointPlusLoin = EucUtils.pointPlusLoin(pointDepart, listePointsRecherche);
            listePointsRecherche.remove(pointPlusLoin);
        }

        int var = listePointsRecherche.size() / 2;

        for (int i = 0; i < var; i++) {
            temp = EucUtils.pointPlusProche(listeLieuxTries.get(i), listePointsRecherche);
            listeLieuxTries.add((Ville2D) temp[0]);
            distanceTotale += (double) temp[1];
            listePointsRecherche.remove((Ville2D) temp[0]);

            temp = EucUtils.pointPlusProche(pileLieuxTries.peek(), listePointsRecherche);
            pileLieuxTries.push((Ville2D) temp[0]);
            distanceTotale += (double) temp[1];
            listePointsRecherche.remove((Ville2D) temp[0]);

        }

        if (pointPlusLoin != null) {
            listeLieuxTries.add(pointPlusLoin);
        }

        while (!pileLieuxTries.isEmpty()) {
            listeLieuxTries.add(pileLieuxTries.pop());
        }

        distanceTotale += EucUtils.distance_entre_deux_points(listeLieuxTries.get(listeLieuxTries.size() - 2),
                pointDepart);

        temp[0] = listeLieuxTries;
        temp[1] = distanceTotale;

        return temp;
    }
}


   