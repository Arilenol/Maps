package fr.sae.app.Utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

import fr.sae.app.EucUtils;
import fr.sae.app.Ville2D;

public class AlgoGlouton {
    private List<Ville2D> listePoints;

    public AlgoGlouton(List<Ville2D> listePoints) {
        this.listePoints = listePoints;

    }

    public static Object[] pluscourtchemin(List<Ville2D> listePointsRecherche) {
        List<Ville2D> ListeLieux = listePointsRecherche;
        List<Ville2D> listeLieuxTriesTemp = new ArrayList<>();
        double distanceTotale = 0;
        Object[] tab = new Object[2];
        
        for (int i = 0; i < ListeLieux.size(); i++) {
            listeLieuxTriesTemp = new ArrayList<>();
            ListeLieux = listePointsRecherche;
            Ville2D pointDepart = ListeLieux.get(i);
            ListeLieux.remove(i);
            listeLieuxTriesTemp.add(pointDepart);
            for (int j = 0; j < ListeLieux.size(); i++) {
                listeLieuxTriesTemp.add((Ville2D) EucUtils.pointPlusProche(listeLieuxTriesTemp.get(j), ListeLieux)[0]);
                distanceTotale += (double) EucUtils.pointPlusProche(listeLieuxTriesTemp.get(j), ListeLieux)[1];
                ListeLieux.remove(listeLieuxTriesTemp.get(j));
            }
            listeLieuxTriesTemp.add(pointDepart);
            distanceTotale+=EucUtils.distance_entre_deux_points(listeLieuxTriesTemp.getLast(), listeLieuxTriesTemp.get(listeLieuxTriesTemp.size()-2));
            if (tab[0] == null) {
                tab[0] = listeLieuxTriesTemp;
                tab[1] = distanceTotale;
            } else {
                if (distanceTotale < (double) tab[1]) {
                    tab[0] = listeLieuxTriesTemp;
                    tab[1] = distanceTotale;
                }
            }
        }

        return tab;

    }

}
