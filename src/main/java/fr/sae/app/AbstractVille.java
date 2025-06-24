package fr.sae.app;

/**
 * Classe abstraite représentant une ville identifiée par un entier.
 * <p>
 * Implémente l'interface {@link Ville} et fournit une implémentation de base
 * pour la gestion de l'identifiant.
 * </p>
 */
public abstract class AbstractVille implements Ville {
	private Integer id;

	/**
	 * Construit une ville avec un identifiant donné.
	 *
	 * @param id identifiant unique de la ville
	 */
	protected AbstractVille(Integer id) {
		this.id = id;
	}

	@Override
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	/**
	 * Renvoie une représentation textuelle de la ville (son identifiant).
	 *
	 * @return une chaîne représentant l'identifiant
	 */
	@Override
	public String toString() {
		return id + "";
	}
}
