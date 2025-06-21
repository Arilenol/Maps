package fr.sae.app;

public class DistanceVille {
  
  private final Ville ville;
  private final double distance;

  public DistanceVille(Ville v, double d) {
    this.ville = v;
    this.distance = d;
  }
  
  public Ville getVille() {
    return ville;
  }
  
  public <T> T getVille(Class<T> classType) {
    return classType.cast(ville);
  }
  
  public double getDistance() {
    return distance;
  }
}
