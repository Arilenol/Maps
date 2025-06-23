package fr.sae.app.utils;
import java.util.ArrayList;
import java.util.List;



import fr.sae.app.TableauVilles;
import fr.sae.app.Ville;

import fr.sae.app.Villes;

/**
 *
 * @author romai
 */
public class AlgoPCCVRUniversel {

    private static final String ALGORITHME_DESCRIPTION =
            "Algorithme PCCVR : avec %s villes pour une distance totale de %s et un temps d'exécution de %s ms";

    private final Villes villes;
    private Villes meilleurChemin;
    private double distanceTotale;
    private long tempsExecution;

    /**
     * Construit un nouvel algorithme glouton universel.
     *
     * @param tableauVilles Le tableau de villes à traiter.
     */
    public AlgoPCCVRUniversel(TableauVilles tableauVilles) {
        villes = new Villes(); 
        villes.addAll(tableauVilles.getTableauVille());

        if (villes.isEmpty()) {
            distanceTotale = 0.0;
            tempsExecution = 0;
            return;
        }

        long debut = System.currentTimeMillis();
        resoudre();
        long fin = System.currentTimeMillis();

        tempsExecution = fin - debut;
    }

    private void resoudre(){

    }

    public Villes getVilles() {
        return villes;
    }

    public Villes getMeilleurChemin() {
        return meilleurChemin;
    }

    public double getDistanceTotale() {
        return distanceTotale;
    }

    public long getTempsExecution() {
        return tempsExecution;
    }
    
}

    