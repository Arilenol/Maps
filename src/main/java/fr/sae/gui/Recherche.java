package fr.sae.gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import fr.sae.app.TableauVilles;
import fr.sae.gui.carte.Carte;

@SuppressWarnings("serial")
public class Recherche extends JDialog {

	private JButton valider;
	private JTextField saisi;
	private JLabel nom;

	public Recherche() {
		this.setTitle("Recherche de fichier");
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		this.setLayout(new BorderLayout());

		this.initComposant();
		this.setMinimumSize(this.getPreferredSize());
		this.setSize(new Dimension(400, 200));
		this.setLocationRelativeTo(null);
		this.setVisible(true);
	}

	private void initComposant() {
		this.valider = new JButton("Valider");
		this.nom = new JLabel("Le nom de votre fichier : ");
		this.saisi = new JTextField();

		JPanel panneauPrinc = new JPanel();
		panneauPrinc.setLayout(new GridBagLayout());
		GridBagConstraints gc = new GridBagConstraints();

		gc.insets = new Insets(5, 5, 10, 5);
		gc.gridx = 0;
		gc.gridy = 0;
		panneauPrinc.add(this.nom, gc);

		gc.gridx = 1;
		gc.weightx = 1;
		gc.fill = GridBagConstraints.HORIZONTAL;
		panneauPrinc.add(this.saisi, gc);

		gc.gridx = 0;
		gc.gridy = 1;
		gc.gridwidth = 2;
		gc.fill = GridBagConstraints.NONE;
		gc.anchor = GridBagConstraints.CENTER;

		// Action du bouton valider
		this.valider.addActionListener(e -> {
			String fichier = this.saisi.getText();
			TableauVilles tab = new TableauVilles();
			try {
				tab.setTableauvilledepFichier(fichier);
				this.dispose();
			} catch (Exception ex) {
				JOptionPane.showMessageDialog(this, "Erreur : " + ex.getMessage() + "\nRéessayer", "Erreur",
						JOptionPane.ERROR_MESSAGE);
			}
			if (tab.getTypeCoordonnees().equals("GEO")) {
				Carte nmf = new Carte(tab);
			} else {
				PlanEuclidien nmf = new PlanEuclidien(tab);
			}


		});

		panneauPrinc.add(this.valider, gc);
		this.add(panneauPrinc);
		this.pack();

	}
}
