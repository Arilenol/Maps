package fr.sae.gui.worksPanels.listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import fr.sae.app.TableauVilles;
import fr.sae.app.Villes;
import fr.sae.app.utils.AlgoInsert;
import fr.sae.gui.ItineraireModel;
import fr.sae.gui.PageAccueil;
import fr.sae.gui.PageTravail;
import fr.sae.gui.PlanItineraire;
import fr.sae.gui.dialogs.ComparerAlgorithmes;
import fr.sae.gui.dialogs.Enregistrer;
import fr.sae.gui.utils.AbstractActionArrierePlan;
import fr.sae.gui.utils.ActionArrierePlan;
import fr.sae.gui.utils.ExecutionActionArrierePlan;
import fr.sae.gui.worksPanels.ActionPanel;
import fr.sae.gui.worksPanels.VillesPanel;
import fr.sae.gui.worksPanels.utils.TableauDesDistances;

public class ActionPanelListeners implements ActionListener {

	private final PlanItineraire monItin;
	private final ActionPanel monPanneau;
	private ExecutionActionArrierePlan execAlgo = new ExecutionActionArrierePlan();
	private ItineraireModel model;

	public ActionPanelListeners(ActionPanel panneau, PlanItineraire plan, ItineraireModel m) {
		this.model = m;
		this.monItin = plan;
		this.monPanneau = panneau;

		this.monPanneau.getCompare().addActionListener(this);
		this.monPanneau.getItineraire().addActionListener(this);
		this.monPanneau.getEnregistrer().addActionListener(this);
		this.monPanneau.getRevenirAccueil().addActionListener(this);
		this.monPanneau.getDistance().addActionListener(this);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Object source = e.getSource();
		JFrame parent = (JFrame) SwingUtilities.getWindowAncestor(this.monPanneau);
		if (source == this.monPanneau.getRevenirAccueil()) {
			if (PageTravail.isSaved()) {
				int result = JOptionPane.showConfirmDialog(parent,
						"Attention, vous n'avez pas enregistré.\nVoulez-vous vraiment quitter ?",
						"Confirmation de fermeture", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

				if (result == JOptionPane.YES_OPTION) {
					new PageAccueil();
					VillesPanel.renitialiserModel();
					parent.dispose();
				}
			} else {
				new PageAccueil();
				VillesPanel.renitialiserModel();
				parent.dispose();
			}

		} else if (source == this.monPanneau.getCompare()) {
			new ComparerAlgorithmes();
		} else if (source == this.monPanneau.getItineraire()) {
			this.execAlgo.execution(actionAlgo);
		} else if (source == this.monPanneau.getEnregistrer()) {
			new Enregistrer(parent);
		} else if (source ==this.monPanneau.getDistance()) {
			new TableauDesDistances(this.monPanneau.getListeVilles());
		}

	}

	public record ResultatItineraire(Villes circuit, double distance) {
	}

	private ActionArrierePlan<ResultatItineraire> actionAlgo = new AbstractActionArrierePlan<>() {
		@Override
		public ResultatItineraire actionEnArrierePlan() {
			AlgoInsert algo = new AlgoInsert(monPanneau.getListeVilles());
			// villes dans l’ordre calculé
			Villes circ = algo.getCircuit(); 
			// en km
			double dist = algo.getDistanceTotale(); 

			return new ResultatItineraire(circ, dist);
		}

		/**
		 * Retour sur l’EDT
		 */
		@Override
		public void retourAction(ResultatItineraire res) {
			notifierVilles(res.circuit(), res.distance());
		}

		private void notifierVilles(Villes circuit, double distance) {

			TableauVilles tab = new TableauVilles();
			circuit.getVilles().forEach(tab::ajouterVille);
			// Mise à jour graphique
			monItin.tracerItineraire(tab);

			// Mise à jour du modèle
			model.setResultat(tab, distance);

			// Marquer la page comme enregistrée
			PageTravail.setSaved(true);
		}
	};

}
