package fr.sae.gui.worksPanels.listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import fr.sae.app.TableauVilles;
import fr.sae.app.Ville;
import fr.sae.app.Villes;
import fr.sae.app.utils.AlgoGloutonUniversel;
import fr.sae.app.utils.AlgoGenetiqueHybride;
import fr.sae.app.utils.AlgoInsert;
import fr.sae.app.utils.AlgoRandomCircuit;
import fr.sae.app.utils.GenerationFichier;
import fr.sae.gui.ItineraireModel;
import fr.sae.gui.PageAccueil;
import fr.sae.gui.PageTravail;
import fr.sae.gui.PlanItineraire;
import fr.sae.gui.dialogs.ChoixAlgoDialog;
import fr.sae.gui.dialogs.ChoixAlgoDialog.Algo;
import fr.sae.gui.dialogs.ComparerAlgorithmesDialog;
import fr.sae.gui.dialogs.EnregistrerDialog;
import fr.sae.gui.dialogs.EnregistrerDialog.TypeEnregistrement;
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
	private Algo choix;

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
		TypeEnregistrement typeEnregistrement;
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
			new ComparerAlgorithmesDialog(parent, true, this.monPanneau.getListeVilles());
		} else if (source == this.monPanneau.getItineraire()) {
			ChoixAlgoDialog dlg = new ChoixAlgoDialog(parent);
			dlg.setVisible(true);
			this.choix = dlg.getChoix();
			this.execAlgo.execution(actionAlgo);
		} else if (source == this.monPanneau.getEnregistrer()) {
			EnregistrerDialog enregistre = new EnregistrerDialog(parent);
			enregistre.setVisible(true);
			typeEnregistrement = enregistre.getChoix();
			String chemin = enregistre.getChemin().getText();
			try {
				if (typeEnregistrement!=null) {
					GenerationFichier.enregistrerFichier(chemin, this.monPanneau.getListeVilles(),
							typeEnregistrement.toString());
				}
			} catch (IOException e1) {
				e1.printStackTrace();
			}
		} else if (source == this.monPanneau.getDistance()) {
			new TableauDesDistances(this.monPanneau.getListeVilles());
		}

	}

	public record ResultatItineraire(String AlgoUtilisee, Villes circuit, double distance) {
	}

	private ActionArrierePlan<ResultatItineraire> actionAlgo = new AbstractActionArrierePlan<>() {
		@Override
		public ResultatItineraire actionEnArrierePlan() {
			if (choix == null) {
				return null;
			}
			return switch (choix) {
			case INSERTION -> lancerInsertion();
			case GLOUTON -> lancerGlouton();
			case RANDOM -> lancerRandom();
			case GENETIQUE -> lancerGenetique();
			default -> null;
			};
		}

		private ResultatItineraire lancerInsertion() {
			AlgoInsert algo = new AlgoInsert(monPanneau.getListeVilles());
			return new ResultatItineraire("Insertion", algo.getCircuit(), algo.getDistanceTotale());
		}

		private ResultatItineraire lancerGlouton() {
			AlgoGloutonUniversel algo = new AlgoGloutonUniversel(monPanneau.getListeVilles());
			return new ResultatItineraire("Glouton", algo.getCircuit(), algo.getDistanceTotale());
		}

		private ResultatItineraire lancerRandom() {
			AlgoRandomCircuit algo = new AlgoRandomCircuit(monPanneau.getListeVilles());

			List<Ville> chemin = new ArrayList<>(algo.getCircuit()); // ← on copie dans une liste modifiable
			double distance = algo.getDistanceTotale();

			Villes circuit = new Villes();
			for (Ville v : chemin) {
				circuit.ajouterVille(v);
			}
			return new ResultatItineraire("Random", circuit, distance);
		}
		
		private ResultatItineraire lancerGenetique() {
			AlgoGenetiqueHybride algo = new AlgoGenetiqueHybride(monPanneau.getListeVilles());
			return new ResultatItineraire("Génétique Hybride", algo.getCircuit(), algo.getDistanceTotale());
		}

		/**
		 * Retour sur l’EDT
		 */
		@Override
		public void retourAction(ResultatItineraire res) {
			if (res != null) {
				notifierVilles(res.AlgoUtilisee, res.circuit(), res.distance());
			}
		}

		private void notifierVilles(String choix, Villes circuit, double distance) {
			TableauVilles tab = new TableauVilles();
			circuit.getVilles().forEach(tab::ajouterVille);
			// Mise à jour graphique
			monItin.tracerItineraire(tab);
			// Mise à jour du modèle
			model.setResultat(choix, tab, distance);
			// Marquer la page comme enregistrée
			PageTravail.setSaved(true);
		}
	};
}
