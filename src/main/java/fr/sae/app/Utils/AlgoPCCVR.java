/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pluscourtchemin;

import java.util.ArrayList;
import java.util.Stack;

/**
 *
 * @author romai
 */
public class AlgoPCCVR {

    private ArrayList<Lieux> listePoints;

    public ListeLieux(ArrayList<Lieux> listePoints) {
        this.listePoints = listePoints;

    }

    public Object[] pointPlusProche(Lieux pointDepart, ArrayList<Lieux> listePointsRecherche) {
        Object[] tab = new Object[2];
        double distanceMini;
        tab[0] = listePointsRecherche.get(0);
        tab[1] = pointDepart.distance_entre_deux_points(listePointsRecherche.get(0));

        for (int i = 1; i < listePointsRecherche.size(); i++) {
            double distance = pointDepart.distance_entre_deux_points(listePointsRecherche.get(i));
            if (distance < (double) tab[1]) {
                tab[0] = listePointsRecherche.get(i);
                tab[1] = distance;
            }

        }
        return tab;

    }

    public Lieux pointPlusLoin(Lieux pointDepart, ArrayList<Lieux> listePointsRecherche) {
        Lieux pointPlusLoin = listePointsRecherche.get(0);
        double distanceMax;
        distanceMax = pointDepart.distance_entre_deux_points(listePointsRecherche.get(0));

        for (int i = 1; i < listePointsRecherche.size(); i++) {
            double distance = pointDepart.distance_entre_deux_points(listePointsRecherche.get(i));
            if (distance > distanceMax) {
                pointPlusLoin = listePointsRecherche.get(i);
                distanceMax = distance;
            }

        }
        return pointPlusLoin;

    }

    public Object[] fonction_plus_court_chemin(Lieux pointDepart, ArrayList<Lieux> listePointsRecherche) {

        ArrayList<Lieux> listeLieuxTries = new ArrayList<>();
        Stack<Lieux> pileLieuxTries = new Stack<>();
        Lieux pointPlusLoin = null;
        double distanceTotale = 0;

        
        Object[] temp = new Object[2];

        listeLieuxTries.add(pointDepart);
        pileLieuxTries.add(pointDepart);
        listePointsRecherche.remove(pointDepart);

        if (listePointsRecherche.size() % 2 != 0) {
            pointPlusLoin = this.pointPlusLoin(pointDepart, listePointsRecherche);
            listePointsRecherche.remove(pointPlusLoin);
        }
        
        int var = listePointsRecherche.size() / 2;

        for (int i = 0; i < var; i++) {
            temp = this.pointPlusProche(listeLieuxTries.get(i), listePointsRecherche);
            listeLieuxTries.add((Lieux) temp[0]);
            distanceTotale += (double) temp[1];
            listePointsRecherche.remove((Lieux) temp[0]);

            temp = this.pointPlusProche(pileLieuxTries.peek(), listePointsRecherche);
            pileLieuxTries.push((Lieux) temp[0]);
            distanceTotale += (double) temp[1];
            listePointsRecherche.remove((Lieux) temp[0]);

        }

        if (pointPlusLoin != null) {
            listeLieuxTries.add(pointPlusLoin);
        }

        while (!pileLieuxTries.isEmpty()) {
            listeLieuxTries.add(pileLieuxTries.pop());
        }

        distanceTotale += listeLieuxTries.get(listeLieuxTries.size() - 2).distance_entre_deux_points(pointDepart);

        temp[0] = listeLieuxTries;
        temp[1] = distanceTotale;

        return temp;
    }

    @Override
    public String toString() {
        StringBuilder res = new StringBuilder();
        for (Lieux listePoint : listePoints) {
            res.append(listePoint);

        }
        return res.toString();
    }

}
