package fr.sae.gui.utils;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.File;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.WindowConstants;

import fr.sae.app.TableauVilles;
import fr.sae.gui.PageAccueil;
import fr.sae.gui.PageTravail;

@SuppressWarnings("serial")
public class Recherche extends JDialog {

	private static final String ERREUR = "Erreur";
	private PageAccueil fenetreParent;
	private JButton valider;
	private JTextField saisi;
	private JLabel nom;

	public Recherche(PageAccueil parent) {
		super(parent, "Rechercher votre texte", true);
		this.fenetreParent = parent;
		setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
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
		valider.addActionListener(e -> {
			String fichier = saisi.getText().trim();
			String projectPath = System.getProperty("user.dir");
			File cheminFichier = null;
			if (fichier.endsWith(".txt")) {
				cheminFichier = new File(projectPath  + "/src/test/ressources/" + fichier) ;
			} else {
				cheminFichier = new File(projectPath  + "/src/test/ressources/" + fichier + ".txt") ;
			}
			if (fichier.isEmpty()) {
				JOptionPane.showMessageDialog(this, "Veuillez choisir un fichier.", ERREUR,
						JOptionPane.ERROR_MESSAGE);
				return;
			}
//			if (!cheminFichier.exists()) {
//				JOptionPane.showMessageDialog(this, "Le fichier n’existe pas :\n" + cheminFichier.getAbsolutePath(),
//						ERREUR, JOptionPane.ERROR_MESSAGE);
//				return;
//			}

			try {
				TableauVilles tab = new TableauVilles();
				tab.setTableauVillesDepFichier(fichier);
				fenetreParent.getFiles().ajouterFichier(cheminFichier);
				fenetreParent.getFiles().sauvegarderDansFichier();
				fenetreParent.dispose();
				this.dispose();

				new PageTravail(tab);

			} catch (Exception ex) {
				ex.printStackTrace(); // pour le débogage console
				JOptionPane.showMessageDialog(this, "Impossible de charger le fichier :\n" + ex.getMessage(), ERREUR,
						JOptionPane.ERROR_MESSAGE);
			}
		});

		panneauPrinc.add(this.valider, gc);
		this.add(panneauPrinc);
		this.pack();

	}
}
