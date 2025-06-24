package fr.sae.app.utils;

import java.util.ArrayList;
import java.util.List;

import fr.sae.app.DistanceVille;
import fr.sae.app.EucUtils;
import fr.sae.app.GeoUtils;
import fr.sae.app.TableauVilles;
import fr.sae.app.Ville;
import fr.sae.app.Ville2D;
import fr.sae.app.Ville3D;
import fr.sae.app.Villes;

/**
 * Algorithme glouton universel pour résoudre le TSP en fonction du type de coordonnées (2D ou 3D).
 */
public class AlgoGloutonUniversel {

    private static final String DESCRIPTION_ALGO =
            "Algorithme Glouton : avec %s villes pour une distance totale de %s et un temps d'exécution de %s ms";

    private final Villes villes = new Villes();
    private Villes meilleurChemin;
    private double distanceTotale;
    private long tempsExecution;

    /**
     * Construit un nouvel algorithme glouton universel.
     *
     * @param tableauVilles Le tableau de villes à traiter.
     */
    public AlgoGloutonUniversel(TableauVilles tableauVilles) {
        villes.addAll(tableauVilles);

        if (villes.isEmpty()) {
            meilleurChemin = new Villes();
            distanceTotale = 0.0;
            tempsExecution = 0;
            return;
        }

        long debut = System.currentTimeMillis();
        resoudre();
        long fin = System.currentTimeMillis();

        tempsExecution = fin - debut;
    }

    /*
     * Modifie les attributs pour obtenir le plus court chemin et la distance de ce chemin
     */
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

    /*
     * Génère le meilleur chemin ainsi que ça distance avec un algo gouton pour des Villes2D
     */
    private void algoGlouton2D() {
        double meilleur = Double.MAX_VALUE;
        Villes meilleurTemp = null;

        for (int i = 0; i < villes.size(); i++) {
            List<Ville2D> aVisiter = new ArrayList<>();
            for (Ville v : villes.getVilles()) aVisiter.add((Ville2D) v);

            Villes chemin = new Villes();
            Ville2D depart = (Ville2D) aVisiter.remove(i);
            Ville2D courant = depart;
            chemin.getVilles().add(depart);

            double distance = 0;

            while (!aVisiter.isEmpty()) {
                DistanceVille prochain = EucUtils.pointPlusProche(courant, aVisiter);
                Ville2D suivant = prochain.getVille(Ville2D.class);
                distance += prochain.getDistance();
                chemin.getVilles().add(suivant);
                aVisiter.remove(suivant);
                courant = suivant;
            }

            distance += EucUtils.distanceEntreDeuxPoints(courant, depart);
            chemin.getVilles().add(depart);

            if (distance < meilleur) {
                meilleur = distance;
                meilleurTemp = chemin;
            }
        }

        distanceTotale = Math.round(meilleur * 100.0) / 100.0;
        meilleurChemin = meilleurTemp;
    }

    /*
     * Génère le meilleur chemin ainsi que ça distance avec un algo gouton pour des Villes3D
     */
    private void algoGlouton3D() {
        int meilleur = Integer.MAX_VALUE;
        Villes meilleurTemp = null;

        for (int i = 0; i < villes.size(); i++) {
            List<Ville3D> aVisiter = new ArrayList<>();
            for (Ville v : villes.getVilles()) aVisiter.add((Ville3D) v);

            Villes chemin = new Villes();
            Ville3D depart = aVisiter.remove(i);
            Ville3D courant = depart;
            chemin.getVilles().add(depart);

            int distance = 0;

            while (!aVisiter.isEmpty()) {
                DistanceVille prochain = GeoUtils.pointPlusProche(courant, aVisiter);
                Ville3D suivant = prochain.getVille(Ville3D.class);
                distance += prochain.getDistance();
                chemin.getVilles().add(suivant);
                aVisiter.remove(suivant);
                courant = suivant;
            }

            distance += GeoUtils.distanceEntreVilles(courant, depart);
            chemin.getVilles().add(depart);

            if (distance < meilleur) {
                meilleur = distance;
                meilleurTemp = chemin;
            }
        }

        distanceTotale = meilleur;
        meilleurChemin = meilleurTemp;
    }

    public Villes getCircuit() {
        return meilleurChemin;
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
