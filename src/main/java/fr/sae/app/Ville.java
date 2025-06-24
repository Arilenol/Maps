package fr.sae.app;

/**
 * Représente une ville avec un identifiant unique.
 * <p>
 * Cette interface définit le contrat de base pour toute entité représentant une
 * ville, en imposant la présence d'un identifiant.
 * </p>
 */
public interface Ville {

	/**
	 * Renvoie l'identifiant unique de la ville.
	 *
	 * @return l'identifiant de la ville
	 */
	Integer getId();
}
