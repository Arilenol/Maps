package fr.sae.gui.worksPanels;

import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.GridBagLayout;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JPanel;

import fr.sae.app.TableauVilles;
import fr.sae.gui.ItineraireModel;
import fr.sae.gui.PlanItineraire;
import fr.sae.gui.worksPanels.listeners.ActionPanelListeners;
import fr.sae.gui.worksPanels.utils.OvalBouton;

/**
 * Panneau latéral contenant les boutons d'action permettant à l'utilisateur
 * d'interagir avec l'application (calculs, comparaisons, enregistrements, etc.).
 */
@SuppressWarnings("serial")
public class ActionPanel extends JPanel {

	private transient TableauVilles listeVilles;
	private transient PlanItineraire monItin;
	private JButton itineraire;
	private JButton compare;
	private JButton distance;
	private JButton enregistrer;
	private JButton revenirAccueil;
	
	public ActionPanel(TableauVilles tab, PlanItineraire plan, ItineraireModel model) {
		this.monItin = plan;
		this.listeVilles = tab;
		this.setVisible(true);
		this.initComposants();
		new ActionPanelListeners(this, monItin, model);
	}

	private void initComposants() {
		this.setLayout(new GridBagLayout());
		JPanel secondaire = new JPanel();
		secondaire.setLayout(new BoxLayout(secondaire, BoxLayout.Y_AXIS));
		
		this.itineraire = new OvalBouton("Calculer Itinéraire");
		boutonEnCliquable(this.itineraire);
		secondaire.add(this.itineraire);
		secondaire.add(Box.createRigidArea(new Dimension(0, 10))); 
		
		this.compare = new OvalBouton("Comparer les algorithmes");
		boutonEnCliquable(this.compare);
		secondaire.add(this.compare);
		secondaire.add(Box.createRigidArea(new Dimension(0, 10))); 
		
		this.distance = new OvalBouton("Distance entre villes");
		boutonEnCliquable(this.distance);
		secondaire.add(this.distance);
		secondaire.add(Box.createRigidArea(new Dimension(0, 10))); 
		
		this.enregistrer = new OvalBouton("Enregistrer...");
		boutonEnCliquable(this.enregistrer);
		secondaire.add(this.enregistrer);
		secondaire.add(Box.createRigidArea(new Dimension(0, 10))); 
		
		this.revenirAccueil = new OvalBouton("Revenir à l'accueil");
		boutonEnCliquable(this.revenirAccueil);
		secondaire.add(this.revenirAccueil);
		this.add(secondaire);
	}
	
	private void boutonEnCliquable(JButton bouton) {
		bouton.setCursor(new Cursor(Cursor.HAND_CURSOR));
	}

	//getters pour les listeners de ActionPanelListeners
	public JButton getItineraire() {
		return itineraire;
	}

	public JButton getCompare() {
		return compare;
	}

	public JButton getEnregistrer() {
		return enregistrer;
	}

	public JButton getRevenirAccueil() {
		return revenirAccueil;
	}

	public TableauVilles getListeVilles() {
		return listeVilles;
	}

	public JButton getDistance() {
		return distance;
	}
}
