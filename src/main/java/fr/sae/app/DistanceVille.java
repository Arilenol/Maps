package fr.sae.app;

import java.util.Objects;

/**
 * <p><strong>DistanceVille</strong> associe une {@link Ville} donnée à sa
 * distance par rapport à un point de référence — par exemple le
 * point de départ d’un itinéraire ou le centre d’une zone de recherche.</p>
 *
 * <p>La classe est immuable : les deux attributs sont <code>final</code> et
 * ne peuvent donc plus être modifiés après construction.</p>
 *
 */
public class DistanceVille {

    private final Ville ville;
    private final double distance;

    /**
     * Construit un couple ville et distance
     *
     * @param v la ville concernée (ne doit pas être {@code null})
     * @param d distance associée en unités métier (kilomètres, milles, etc.)
     * @throws NullPointerException si {@code v} est {@code null}
     */
    public DistanceVille(Ville v, double d) {
        this.ville = Objects.requireNonNull(v, "ville");
        this.distance = d;
    }

    /**
     * Renvoie la ville associée.
     *
     * @return l’instance de {@link Ville}
     */
    public Ville getVille() {
        return ville;
    }

    /**
     * Renvoie la ville « typée » (cast) dans le type demandé.
     *
     * <p>Utile si {@link Ville} est une classe de base et que vous avez en réalité
     * stocké un sous-type (par ex. <code>Capitale</code>) ; 
     * cette méthode effectue alors le cast sans avertissement.</p>
     *
     * @param <T>        type cible du cast
     * @param classType  classe représentant {@code T}
     * @return la ville castée en {@code T}
     * @throws ClassCastException si {@code ville} n’est pas une instance de {@code T}
     */
    public <T> T getVille(Class<T> classType) {
        return classType.cast(ville);
    }

    /**
     * Renvoie la distance associée à la ville.
     *
     * @return distance en unités métier (en kilomètre)
     */
    public double getDistance() {
        return distance;
    }
}

