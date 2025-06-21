package fr.sae.gui;

import fr.sae.app.TableauVilles;

public interface PlanItineraire {
	/** points exprimés dans le système de coordonnées propre au plan */
	void tracerItineraire(TableauVilles chemin);
}
