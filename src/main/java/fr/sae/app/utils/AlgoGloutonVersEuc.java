package fr.sae.app.utils;

import java.util.ArrayList;
import java.util.List;

import fr.sae.app.DistanceVille;
import fr.sae.app.EucUtils;
import fr.sae.app.Ville2D;

public class AlgoGloutonVersEuc {

    /**
     * Renvoie un tableau contenant la liste des villes triées selon un algorithme
     * glouton
     * 
     * @author Romain DC
     * @param listePointsRecherche List<Ville2D> La liste des points dans un plan
     *                             euclidien
     * @return tab Object[] contient le chemin à l'indice 0 et sa distance à
     *         l'indice 1
     */
    public static Object[] triSelonAlgoGlouton(List<Ville2D> listePointsRecherche) {
        long t5 = System.nanoTime();
        Object[] tab = new Object[3]; // [chemin, distanceMin,tmps_exécution]
        tab[1] = Double.MAX_VALUE;

        for (int i = 0; i < listePointsRecherche.size(); i++) {
            List<Ville2D> listeLieux = new ArrayList<>(listePointsRecherche); // copie
            List<Ville2D> cheminTemp = new ArrayList<>();
            double distanceTotale = 0;

            listeLieux.remove(i);
            Ville2D pointDepart = listeLieux.get(i);
            cheminTemp.add(pointDepart);

            Ville2D current = pointDepart;

            while (!listeLieux.isEmpty()) {
                DistanceVille pointPlusProche = EucUtils.pointPlusProche(current, listeLieux);
                Ville2D prochain = pointPlusProche.getVille(Ville2D.class);

                cheminTemp.add(prochain);
                distanceTotale += pointPlusProche.getDistance();
                listeLieux.remove(prochain);
                current = prochain;
            }

            // Retour au point de départ
            distanceTotale += EucUtils.distanceEntreDeuxPoints(current, pointDepart);
            cheminTemp.add(pointDepart);

            if ((double) tab[1] > distanceTotale) {
                tab[0] = cheminTemp;
                tab[1] = Math.round(distanceTotale * 100.0) / 100.0;
            }
        }
        long t6 = System.nanoTime();
        tab[3]=t6-t5;

        return tab;
    }

}
