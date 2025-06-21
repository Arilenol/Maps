package fr.sae.app;

import java.util.List;

public class ParcoursVilles {

  private final Villes villesParcourues;
  private final long distanceParcourue;

  public ParcoursVilles(List<Ville> parcours, long distanceTotale) {
    this.villesParcourues = new Villes(parcours);
    this.distanceParcourue = distanceTotale;
  }
  
  public Villes getVillesParcourues() {
    return villesParcourues;
  }
  
  public long getDistanceParcourue() {
    return distanceParcourue;
  }
}
