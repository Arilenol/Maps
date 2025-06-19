package fr.sae.app.utils;

import java.util.ArrayList;
import java.util.List;

import fr.sae.app.GeoUtils;
import fr.sae.app.Ville3D;

public class AlgoGloutonVersGeo {

    /**
     * Renvoie un tableau contenant la liste des villes triées selon un algorithme
     * glouton
     * 
     * @author Romain DC
     * @param listePointsRecherche List<Ville3D> La liste des points avec des
     *                             coordonnées géographiques
     * 
     * @return tab Object[] contient le chemin à l'indice 0 et sa distance à
     *         l'indice 1
     */
    public static Object[] FctAlgoGlouton(List<Ville3D> listePointsRecherche) {
        long t5 = System.nanoTime();
        Object[] tab = new Object[3]; // [chemin, distanceMin,tmps_exécution]
        tab[1] = Double.MAX_VALUE;

        for (int i = 0; i < listePointsRecherche.size(); i++) {
            List<Ville3D> ListeLieux = new ArrayList<>(listePointsRecherche); // copie
            List<Ville3D> cheminTemp = new ArrayList<>();
            double distanceTotale = 0;

            Ville3D pointDepart = ListeLieux.get(i);
            ListeLieux.remove(i);
            cheminTemp.add(pointDepart);

            Ville3D current = pointDepart;

            while (!ListeLieux.isEmpty()) {
                Object[] res = GeoUtils.pointPlusProche(current, ListeLieux);
                Ville3D prochain = (Ville3D) res[0];
                double dist = (double) res[1];

                cheminTemp.add(prochain);
                distanceTotale += dist;
                ListeLieux.remove(prochain);
                current = prochain;
            }

            // Retour au point de départ
            distanceTotale += GeoUtils.convertirVers3D(current, pointDepart);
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
