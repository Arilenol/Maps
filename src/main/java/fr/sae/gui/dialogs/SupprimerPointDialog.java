package fr.sae.gui.dialogs;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.ArrayList;
import java.util.List;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;

import fr.sae.app.TableauVilles;
import fr.sae.app.Ville;

/**
 * Boîte de dialogue modale permettant à l'utilisateur de sélectionner et
 * supprimer une ou plusieurs villes d'une liste. Affiche une liste des villes
 * actuelles (en coordonnées 2D ou 3D selon {@link TableauVilles}), et permet la
 * sélection multiple avec confirmation avant suppression.
 *
 * <p>
 * Les identifiants des villes supprimées sont récupérables via
 * {@link #getRemainingPoints()}.
 * </p>
 * 
 * <p>
 * Utilisation typique :
 * 
 * <pre>{@code
 * SupprimerPointDialog dialog = new SupprimerPointDialog(parentFrame, tableauVilles);
 * dialog.setVisible(true);
 * List<Integer> idsSupprimes = dialog.getRemainingPoints();
 * }</pre>
 * </p>
 *
 *
 */
@SuppressWarnings("serial")
public class SupprimerPointDialog extends JDialog {

	private JFrame fenetreParent;
	private transient TableauVilles tab;
	private final DefaultListModel<Ville> listModel = new DefaultListModel<>();
	private final JList<Ville> maListe = new JList<>(listModel);
	private JButton ok;
	private List<Integer> resSuppr;

	/**
	 * @param parent fenêtre parent
	 * @param points liste des points (par ex. "id 1", "id 2", "id 3", etc.)
	 */
	public SupprimerPointDialog(JFrame parent, TableauVilles points) {
		super(parent, "Suppression de point", true);
		this.resSuppr = new ArrayList<>();
		this.tab = points;
		this.fenetreParent = parent;
		this.initComposants();
		this.initEcouteurs();
		setPreferredSize(new Dimension(300, 250));
		pack();
		setLocationRelativeTo(parent);
	}

	// Renvoie la liste des index des points supprimés
	public List<Integer> getRemainingPoints() {
		return this.resSuppr;
	}

	private void initComposants() {
		// initialisation des composants de la fenetre
		JLabel titre = new JLabel("Quel point souhaitez-vous supprimer ?");
		titre.setFont(titre.getFont().deriveFont(Font.BOLD));

		// On remplit le modèle avec les villes du bon type selon les coordonnées
		if ("GEO".equals(this.tab.getTypeCoordonnees())) {
			this.tab.getTableauVille3D().forEach(this.listModel::addElement);
		} else {
			this.tab.getTableauVille2D().forEach(this.listModel::addElement);
		}

		maListe.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
		maListe.setVisibleRowCount(8);
		JScrollPane scroll = new JScrollPane(maListe);

		this.ok = new JButton("OK");

		// On place le bouton dans un sous‑panel pour l’aligner proprement
		JPanel southPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
		southPanel.add(ok);

		this.setLayout(new BorderLayout(10, 10));
		// titre en haut
		this.add(titre, BorderLayout.NORTH);
		// liste au centre
		this.add(scroll, BorderLayout.CENTER);
		// OK en bas à droite
		this.add(southPanel, BorderLayout.SOUTH);

		// Taille préférée et centrage éventuel
		this.pack();
		this.setLocationRelativeTo(getParent());
	}

	private void initEcouteurs() {
		this.ok.addActionListener(e -> {
			List<Ville> selection = this.maListe.getSelectedValuesList();

			if (selection.isEmpty()) {
				JOptionPane.showMessageDialog(fenetreParent, "Aucune ville sélectionnée.", "Information",
						JOptionPane.INFORMATION_MESSAGE);
				return;
			}

			// Création d’un message lisible
			StringBuilder noms = new StringBuilder();
			for (Ville v : selection) {
				noms.append("• ID ").append(v.getId()).append("\n");
			}

			int res = JOptionPane.showConfirmDialog(this, "Confirmer la suppression des villes suivantes ?\n\n" + noms,
					"Confirmation", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

			if (res == JOptionPane.YES_OPTION) {
				selection.forEach(ville -> this.resSuppr.add(ville.getId()));
				this.dispose();
			}
		});
	}

}
