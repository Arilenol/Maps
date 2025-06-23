package fr.sae.app.utils;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

import fr.sae.app.DistanceVille;
import fr.sae.app.EucUtils;
import fr.sae.app.ParcoursVilles;
import fr.sae.app.Ville;
import fr.sae.app.Ville2D;

/**
 *
 * @author romai
 */
public class AlgoPCCVRVersEuc {

    private List<Ville2D> listePoints;

    public AlgoPCCVRVersEuc(List<Ville2D> listePoints) {
        this.listePoints = listePoints;

    }

    /**
     * Renvoie un tableau contenant la liste des villes triées selon un algorithme en cercle
     * 
     * @author Romain DC
     * @param listePointsRecherche List<Ville2D> La liste des points dans un plan euclidien
     * @param pointDepart Ville2D le point de départ pour le parcours 
     * @return tab Object[] contient le chemin à l'indice 0 et sa distance à l'indice 1
     */
    public static ParcoursVilles plusCourtCheminDepuisPointDepart(Ville2D pointDepart, List<Ville2D> listePointsRecherche) {
        List<Ville> listeLieuxTries = new ArrayList<>();
        Stack<Ville> pileLieuxTries = new Stack<>();
        Ville pointPlusLoin = null;
        double distanceTotale = 0;

        listeLieuxTries.add(pointDepart);
        pileLieuxTries.add(pointDepart);
        listePointsRecherche.remove(pointDepart);

        if (listePointsRecherche.size() % 2 != 0) {
            pointPlusLoin = EucUtils.pointPlusLoin(pointDepart, listePointsRecherche);
            listePointsRecherche.remove(pointPlusLoin);
        }

        int moitiePoints = listePointsRecherche.size() / 2;

        for (int i = 0; i < moitiePoints; i++) {
            if (listeLieuxTries.get(i) instanceof Ville2D ville2D) {
              DistanceVille distanceVille = EucUtils.pointPlusProche(ville2D, listePointsRecherche);
              listeLieuxTries.add(distanceVille.getVille());
              distanceTotale += distanceVille.getDistance();
              listePointsRecherche.remove(distanceVille.getVille());
            }
            
            if (pileLieuxTries.peek() instanceof Ville2D ville2D) {
              DistanceVille distanceVille = EucUtils.pointPlusProche(ville2D, listePointsRecherche);
              pileLieuxTries.push(distanceVille.getVille());
              distanceTotale += distanceVille.getDistance();
              listePointsRecherche.remove(distanceVille.getVille());
            }
        }

        if (pointPlusLoin != null) {
            listeLieuxTries.add(pointPlusLoin);
        }

        while (!pileLieuxTries.isEmpty()) {
            listeLieuxTries.add(pileLieuxTries.pop());
        }

        Ville2D ville2D = (Ville2D) listeLieuxTries.get(listeLieuxTries.size() - 2);
        distanceTotale += EucUtils.distanceEntreDeuxPoints(ville2D, pointDepart);

        return new ParcoursVilles(listeLieuxTries, (long) (Math.round(distanceTotale * 100.0) / 100.0));
    }

    /**
     * Renvoie un tableau contenant la liste des villes triées selon un algorithme en cercle combiné avec le glouton pour un résultat plus court
     * 
     * @author Romain DC
     * @param listePointsRecherche List<Ville2D> La liste des points dans un plan euclidien
     * @return tab Object[] contient le chemin à l'indice 0 et sa distance à l'indice 1
     */   
    public static ParcoursVilles plusCourtCheminGlouton(List<Ville2D> listePointsRecherche) {
        ParcoursVilles parcoursMinimum = null;
   
        for (int i = 0; i < listePointsRecherche.size(); i++) {
            Ville2D pointDepart = listePointsRecherche.get(i);
            List<Ville2D> copieListe = new ArrayList<>(listePointsRecherche);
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
        for (Ville2D listePoint : listePoints) {
            res.append(listePoint);

        }
        return res.toString();
    }

}
