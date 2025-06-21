package fr.sae.app.utils;

import static java.time.temporal.ChronoUnit.NANOS;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

import fr.sae.app.ParcoursVilles;
import fr.sae.app.TableauVilles;
import fr.sae.app.Ville2D;
import fr.sae.app.Ville3D;
import fr.sae.app.Villes;

public class AlgoPCCVRBiVers {

    private Villes listeLieuxTries;
    private TableauVilles parametre;
    private long tempsExecution;

    public AlgoPCCVRBiVers(TableauVilles parametre) {
        this.parametre = parametre;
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
          listeLieuxTries = plusCourtChemin.getVillesParcourues();
        }
    }

    public Villes getListeLieuxTries() {
        return listeLieuxTries;
    }

    public void setListeLieuxTries(Villes listeLieuxTries) {
        this.listeLieuxTries = listeLieuxTries;
    }

    public TableauVilles getParametre() {
        return parametre;
    }

    public void setParametre(TableauVilles parametre) {
        this.parametre = parametre;
    }

    public long getTempsExecution() {
        return tempsExecution;
    }

    

    


}
