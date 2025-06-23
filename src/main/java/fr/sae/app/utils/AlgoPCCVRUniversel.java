package fr.sae.app.utils;

import static java.time.temporal.ChronoUnit.NANOS;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import fr.sae.app.ParcoursVilles;
import fr.sae.app.TableauVilles;
import fr.sae.app.Ville;
import fr.sae.app.Ville2D;
import fr.sae.app.Ville3D;
import fr.sae.app.Villes;

public class AlgoPCCVRUniversel {

    private static final String DESCRIPTION_ALGO =
            "Algorithme Glouton : avec %s villes pour une distance totale de %s et un temps d'exécution de %s ms";

    private final List<Ville> villes = new ArrayList<>();
    private Villes meilleurChemin;
    private double distanceTotale;
    private long tempsExecution;

    public AlgoPCCVRUniversel(TableauVilles parametre) {
        var t0 = Instant.now();
        ParcoursVilles plusCourtChemin = null;
        List<Ville2D> tableauVille2D = parametre.getTableauVille2D();
        if (!tableauVille2D.isEmpty()) {
          plusCourtChemin = AlgoPCCVRVersEuc.plusCourtCheminGlouton(tableauVille2D);
        } else {
          List<Ville3D> tableauVille3D = parametre.getTableauVille3D();
          if (!tableauVille3D.isEmpty()) {
            plusCourtChemin = AlgoPCCVRVersGeo.plusCourtCheminGlouton(tableauVille3D);
          }
        }
        if (plusCourtChemin != null) {
          var t1 = Instant.now();
          var duration = Duration.between(t0, t1);
          tempsExecution = duration.get(NANOS);
          meilleurChemin = plusCourtChemin.getVillesParcourues();
        }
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
