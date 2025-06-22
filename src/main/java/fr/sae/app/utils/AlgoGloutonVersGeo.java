package fr.sae.app.utils;

import java.util.ArrayList;
import java.util.List;

import fr.sae.app.DistanceVille;
import fr.sae.app.GeoUtils;
import fr.sae.app.TableauVilles;
import fr.sae.app.Ville3D;

public class AlgoGloutonVersGeo {

    /**
     * Renvoie un tableau contenant la liste des villes triées selon un algorithme
     * glouton
     * 
     * @author Romain DC
     * @param tableauVilles List<Ville3D> La liste des points avec des
     *                             coordonnées géographiques
     * 
     * @return tab Object[] contient le chemin à l'indice 0 et sa distance à
     *         l'indice 1
     */
    public static Object[] triSelonAlgoGlouton(TableauVilles tableauVilles) {
        long t5 = System.nanoTime();
        Object[] tab = new Object[3]; // [chemin, distanceMin,tmps_exécution]
        tab[1] = Double.MAX_VALUE;

        for (int i = 0; i < tableauVilles.getTableauVille().size(); i++) {
            List<Ville3D> listeLieux = new ArrayList<>(tableauVilles.getTableauVille3D()); // copie
            List<Ville3D> cheminTemp = new ArrayList<>();
            int distanceTotale = 0;

            Ville3D pointDepart = listeLieux.get(i);
            listeLieux.remove(i);
            cheminTemp.add(pointDepart);

            Ville3D current = pointDepart;

            while (!listeLieux.isEmpty()) {
              
                DistanceVille pointPlusProche = GeoUtils.pointPlusProche(current, listeLieux);
                Ville3D prochain = pointPlusProche.getVille(Ville3D.class);

                cheminTemp.add(prochain);
                distanceTotale += pointPlusProche.getDistance();
                listeLieux.remove(prochain);
                current = prochain;
            }

            // Retour au point de départ
            distanceTotale += GeoUtils.distanceEntreVilles(current, pointDepart);
            cheminTemp.add(pointDepart);

            if ((double) tab[1] > distanceTotale) {
                tab[0] = cheminTemp;
                tab[1] = Math.round(distanceTotale * 100.0) / 100.0;

            }
        }

        long t6 = System.nanoTime();
        tab[2]=t6-t5;
        return tab;
    }

}
