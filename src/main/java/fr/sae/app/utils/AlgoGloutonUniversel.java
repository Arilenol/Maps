package fr.sae.app.utils;

import fr.sae.app.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Algorithme glouton universel pour résoudre le TSP en fonction du type de coordonnées (2D ou 3D).
 */
public class AlgoGloutonUniversel {

    private static final String DESCRIPTION_ALGO =
            "Algorithme Glouton : avec %s villes pour une distance totale de %s et un temps d'exécution de %s ms";

    private final List<Ville> villes = new ArrayList<>();
    private List<Ville> meilleurChemin;
    private double distanceTotale;
    private long tempsExecution;

    /**
     * Construit un nouvel algorithme glouton universel.
     *
     * @param tableauVilles Le tableau de villes à traiter.
     */
    public AlgoGloutonUniversel(TableauVilles tableauVilles) {
        villes.addAll(tableauVilles.getTableauVille());

        if (villes.isEmpty()) {
            meilleurChemin = new ArrayList<>();
            distanceTotale = 0.0;
            tempsExecution = 0;
            return;
        }

        long debut = System.currentTimeMillis();
        resoudre();
        long fin = System.currentTimeMillis();

        tempsExecution = fin - debut;
    }

    private void resoudre() {
        Ville exemple = villes.get(0);

        if (exemple instanceof Ville2D) {
            algoGlouton2D();
        } else if (exemple instanceof Ville3D) {
            algoGlouton3D();
        } else {
            throw new IllegalArgumentException("Type de ville non supporté : " + exemple.getClass().getSimpleName());
        }
    }

    private void algoGlouton2D() {
        double meilleur = Double.MAX_VALUE;
        List<Ville> meilleurTemp = null;

        for (int i = 0; i < villes.size(); i++) {
            List<Ville2D> aVisiter = new ArrayList<>();
            for (Ville v : villes) aVisiter.add((Ville2D) v);

            List<Ville> chemin = new ArrayList<>();
            Ville2D depart = (Ville2D) aVisiter.remove(i);
            Ville2D courant = depart;
            chemin.add(depart);

            double distance = 0;

            while (!aVisiter.isEmpty()) {
                DistanceVille prochain = EucUtils.pointPlusProche(courant, aVisiter);
                Ville2D suivant = prochain.getVille(Ville2D.class);
                distance += prochain.getDistance();
                chemin.add(suivant);
                aVisiter.remove(suivant);
                courant = suivant;
            }

            distance += EucUtils.distanceEntreDeuxPoints(courant, depart);
            chemin.add(depart);

            if (distance < meilleur) {
                meilleur = distance;
                meilleurTemp = chemin;
            }
        }

        distanceTotale = Math.round(meilleur * 100.0) / 100.0;
        meilleurChemin = meilleurTemp;
    }

    private void algoGlouton3D() {
        int meilleur = Integer.MAX_VALUE;
        List<Ville> meilleurTemp = null;

        for (int i = 0; i < villes.size(); i++) {
            List<Ville3D> aVisiter = new ArrayList<>();
            for (Ville v : villes) aVisiter.add((Ville3D) v);

            List<Ville> chemin = new ArrayList<>();
            Ville3D depart = aVisiter.remove(i);
            Ville3D courant = depart;
            chemin.add(depart);

            int distance = 0;

            while (!aVisiter.isEmpty()) {
                DistanceVille prochain = GeoUtils.pointPlusProche(courant, aVisiter);
                Ville3D suivant = prochain.getVille(Ville3D.class);
                distance += prochain.getDistance();
                chemin.add(suivant);
                aVisiter.remove(suivant);
                courant = suivant;
            }

            distance += GeoUtils.distanceEntreVilles(courant, depart);
            chemin.add(depart);

            if (distance < meilleur) {
                meilleur = distance;
                meilleurTemp = chemin;
            }
        }

        distanceTotale = meilleur;
        meilleurChemin = meilleurTemp;
    }

    public Villes getCircuit() {
        return new Villes(meilleurChemin);
    }

    public double getDistanceTotale() {
        return distanceTotale;
    }

    public long getTempsExecution() {
        return tempsExecution;
    }

    public int getNombreVilles() {
        return villes.size();
    }

    @Override
    public String toString() {
        return String.format(DESCRIPTION_ALGO, getNombreVilles(), getDistanceTotale(), getTempsExecution());
    }
}
