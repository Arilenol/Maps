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

	public void addPropertyChangeListener(PropertyChangeListener l) {
		pcs.addPropertyChangeListener(l);
	}

	public void removePropertyChangeListener(PropertyChangeListener l) {
		pcs.removePropertyChangeListener(l);
	}

	// Méthode appelée par l’algorithme une fois le résultat connu :
	public void setResultat(String choixAlg, TableauVilles nvChemin, double nvDist) {
		TableauVilles oldChemin = this.chemin;
		this.choixAlgo = choixAlg;
		this.chemin = nvChemin;
		this.distanceTotale = nvDist;
		pcs.firePropertyChange("itineraire",oldChemin, nvChemin);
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
