package fr.sae.gui;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

import fr.sae.app.TableauVilles;

public class ItineraireModel {

	// la liste après algo des villes
	private TableauVilles chemin;
	private String choixAlgo;
	private double distanceTotale;
	private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);

	/**
	 * Ajoute un écouteur pour être notifié des changements de l’itinéraire.
	 *
	 * @param l l’écouteur à enregistrer
	 */
	public void addPropertyChangeListener(PropertyChangeListener l) {
		pcs.addPropertyChangeListener(l);
	}

	/**
	 * Supprime un écouteur précédemment enregistré.
	 *
	 * @param l l’écouteur à retirer
	 */
	public void removePropertyChangeListener(PropertyChangeListener l) {
		pcs.removePropertyChangeListener(l);
	}

	/**
	 * Met à jour les résultats du calcul d’itinéraire : - le chemin des villes, -
	 * le nom de l’algorithme utilisé, - et la distance totale.
	 *
	 * <p>
	 * Déclenche un événement {@code PropertyChange} nommé {@code "itineraire"} pour
	 * notifier les observateurs du nouveau chemin.
	 * </p>
	 *
	 * @param choixAlg nom de l’algorithme utilisé
	 * @param nvChemin nouvel itinéraire calculé (liste ordonnée de villes)
	 * @param nvDist   distance totale du nouvel itinéraire
	 */
	public void setResultat(String choixAlg, TableauVilles nvChemin, double nvDist) {
		TableauVilles oldChemin = this.chemin;
		this.choixAlgo = choixAlg;
		this.chemin = nvChemin;
		this.distanceTotale = nvDist;
		pcs.firePropertyChange("itineraire", oldChemin, nvChemin);
	}

	public TableauVilles getChemin() {
		return chemin;
	}

	public double getDistance() {
		return distanceTotale;
	}

	public String getChoixAlgo() {
		return choixAlgo;
	}

}
