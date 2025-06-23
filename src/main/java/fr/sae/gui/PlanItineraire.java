package fr.sae.gui;

import fr.sae.app.TableauVilles;

public interface PlanItineraire {

	/**
	 * Trace l'itinéraire correspondant à une liste de villes donnée.
	 * <p>
	 * Cette méthode utilise les coordonnées des villes fournies dans 
	 * l'objet {@code TableauVilles} pour construire une série de points 
	 * représentant le chemin, puis affiche cette trajectoire sur le graphique.
	 * Elle ajoute également des annotations indiquant la distance entre 
	 * chaque paire consécutive de villes sur le tracé.
	 * </p>
	 *
	 * @param chemin un objet {@link TableauVilles} contenant la liste ordonnée 
	 *               des villes à tracer dans l'itinéraire. Chaque ville doit 
	 *               contenir ses coordonnées (x/latitude, y/longitude).
	 */
	void tracerItineraire(TableauVilles chemin);
}
