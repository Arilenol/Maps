package fr.sae.app.utils;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

import fr.sae.app.DistanceVille;
import fr.sae.app.GeoUtils;
import fr.sae.app.ParcoursVilles;
import fr.sae.app.Ville;
import fr.sae.app.Ville3D;

/**
 *
 * @author romai
 */
public class AlgoPCCVRVersGeo {

    private List<Ville3D> listePoints;

    public AlgoPCCVRVersGeo(List<Ville3D> listePoints) {
        this.listePoints = listePoints;

    }

    /**
     * Renvoie un tableau contenant la liste des villes triées selon un algorithme en cercle
     * 
     * @author Romain DC
     * @param listePointsRecherche List<Ville3D> La liste des points dans un plan euclidien
     * @param pointDepart Ville3D le point de départ pour le parcours 
     * @return le parcours des villes et la distance parcourue
     */
    public static ParcoursVilles plusCourtCheminDepuisPointDepart(Ville3D pointDepart, List<Ville3D> listePointsRecherche) {

        List<Ville> listeLieuxTries = new ArrayList<>();
        Stack<Ville> pileLieuxTries = new Stack<>();
        Ville pointPlusLoin = null;
        long distanceTotale = 0;

        listeLieuxTries.add(pointDepart);
        pileLieuxTries.add(pointDepart);
        listePointsRecherche.remove(pointDepart);

        if (listePointsRecherche.size() % 2 != 0) {
            pointPlusLoin = GeoUtils.pointPlusLoin(pointDepart, listePointsRecherche);
            listePointsRecherche.remove(pointPlusLoin);
        }

        int moitiePoints = listePointsRecherche.size() / 2;

        for (int i = 0; i < moitiePoints; i++) {
            if (listeLieuxTries.get(i) instanceof Ville3D ville3D) {
              DistanceVille pointPlusProche = GeoUtils.pointPlusProche(ville3D, listePointsRecherche);
              listeLieuxTries.add(pointPlusProche.getVille());
              distanceTotale += pointPlusProche.getDistance();
              listePointsRecherche.remove(pointPlusProche.getVille());
            }

            if (pileLieuxTries.peek() instanceof Ville3D ville3D) {
              DistanceVille pointPlusProche = GeoUtils.pointPlusProche(ville3D, listePointsRecherche);
              pileLieuxTries.push(pointPlusProche.getVille());
              distanceTotale += pointPlusProche.getDistance();
              listePointsRecherche.remove(pointPlusProche.getVille());
            }
        }

        if (pointPlusLoin != null) {
            listeLieuxTries.add(pointPlusLoin);
        }

        while (!pileLieuxTries.isEmpty()) {
            listeLieuxTries.add(pileLieuxTries.pop());
        }

        Ville3D ville3D = (Ville3D) listeLieuxTries.get(listeLieuxTries.size() - 2);
        distanceTotale += GeoUtils.distanceEntreVilles(ville3D, pointDepart);

        return new ParcoursVilles(listeLieuxTries, (long) (Math.round(distanceTotale * 100.0) / 100.0));
    }

    /**
     * Renvoie un tableau contenant la liste des villes triées selon un algorithme en cercle combiné avec le glouton pour un résultat plus court
     * 
     * @author Romain DC
     * @param listePointsRecherche List<Ville3D> La liste des points dans un plan euclidien
     * @return le chemin des villes à parcourir et la distance totale parcourue {@linkplain ParcoursVilles}, {@code null} si parcours impossible.
     */   
    public static ParcoursVilles plusCourtCheminGlouton(List<Ville3D> listePointsRecherche) {
      
      ParcoursVilles parcoursMinimum = null;
  
      for (int i = 0; i < listePointsRecherche.size(); i++) {
          Ville3D pointDepart = listePointsRecherche.get(i);
          List<Ville3D> copieListe = new ArrayList<>(listePointsRecherche);
          ParcoursVilles parcoursVilles = plusCourtCheminDepuisPointDepart(pointDepart, copieListe);
  
          if (parcoursMinimum == null || parcoursVilles.getDistanceParcourue() < parcoursMinimum.getDistanceParcourue()) {
            parcoursMinimum = parcoursVilles;
          }
      }
  
      return parcoursMinimum;
    }


    @Override
    public String toString() {
        StringBuilder res = new StringBuilder();
        for (Ville3D listePoint : listePoints) {
            res.append(listePoint);

        }
        return res.toString();
    }

}
