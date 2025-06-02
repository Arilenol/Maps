package fr.sae.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.File;
import java.io.IOException;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.filechooser.FileNameExtensionFilter;

import fr.sae.app.TableauVilles;


@SuppressWarnings("serial")
public class PageAccueil extends JFrame {

	private JLabel textAccueil;
	private JLabel start;
	private JButton nouvFichier;
	private JButton ouvrir;
	private JButton recherche;
	private JMenuBar menu;
	protected JMenuItem nouv;
	protected JMenuItem quitter;
	protected JMenuItem ouvrirMenu;
	private JLabel titre;
	private File fichierchoisi;

	public PageAccueil() {
		this.setTitle("Page d'accueil");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLayout(new BorderLayout());

		this.initComposant();
		this.initEcouteurs();
		this.setMinimumSize(new Dimension(700, 550));
		this.setLocationRelativeTo(null);
		this.setExtendedState(JFrame.MAXIMIZED_BOTH);
		this.setVisible(true);

	}

	public void initComposant() {
		// Initialisation de tous les composants
		this.ouvrir = new JButton("Ouvrir...");
		this.titre = new JLabel("SPS");
		this.textAccueil = new JLabel("Shortest path search");
		JMenu fichier = new JMenu("Fichier");
		this.nouvFichier = new JButton("Nouveau fichier...");
		this.menu = new JMenuBar();
		this.nouv = new JMenuItem("Nouv Fichier...");
		this.quitter = new JMenuItem("Quitter");
		this.ouvrirMenu = new JMenuItem("Ouvrir Fichier...");
		this.start = new JLabel("Commencer : ");
		this.recherche = new JButton("Rechercher mon fichier...");

		// modification des boutons en texte cliquable
		this.buttonToClicable(this.getOuvrir());
		this.buttonToClicable(this.nouvFichier);
		this.buttonToClicable(this.recherche);
		

		// Position des composants
		JPanel panneauPrinc = new JPanel();
		JPanel panneauButton = new JPanel();
		panneauPrinc.setLayout(new BorderLayout());
		panneauButton.setLayout(new GridBagLayout());
		GridBagConstraints gc = new GridBagConstraints();

		gc.gridy = 0;
		gc.gridx = 0;
		gc.anchor = GridBagConstraints.WEST;
		this.getTitre().setFont(new Font("SansSerif", Font.BOLD, 32)); // 24 = taille du texte
		panneauButton.add(this.getTitre(), gc);

		
		gc.gridy = 1;
		gc.insets = new Insets(5, 0, 13, 0); // marge bas = 13px
		this.textAccueil.setFont(new Font("SansSerif", Font.BOLD, 25)); 
		panneauButton.add(this.textAccueil, gc);

		
		gc.gridy = 2;
		gc.insets = new Insets(0, 0, 10, 0); // pas de marge supplémentaire ici
		this.start.setFont(new Font("SansSerif", Font.PLAIN, 18)); 
		panneauButton.add(this.start, gc);


		gc.gridy = 4;
		gc.insets = new Insets(0, 0, 0, 0);
		panneauButton.add(this.nouvFichier, gc);

		gc.gridy = 5;
		panneauButton.add(this.getOuvrir(), gc);
		
		gc.gridy = 6;
		panneauButton.add(this.recherche,gc);

		fichier.add(this.nouv);
		fichier.add(this.ouvrirMenu);
		fichier.add(this.quitter);
		this.menu.add(fichier);
		this.setJMenuBar(menu);
		panneauPrinc.add(panneauButton, BorderLayout.CENTER);

		this.add(panneauPrinc);
		this.pack();



	}
	
	public void initEcouteurs() {
		// Action des boutons
		this.quitter.addActionListener(e -> this.dispose());
		this.ouvrirMenu.addActionListener(e -> ouvrirFichierDepuisBouton());
		this.getOuvrir().addActionListener(e -> ouvrirFichierDepuisBouton());
		this.recherche.addActionListener(e -> new Recherche());
		
	}

	private void ouvrirFichierDepuisBouton() {
		File repertoirecourant = null;
		try {
			repertoirecourant = new File(".").getCanonicalFile();
		} catch (IOException e) {
			e.printStackTrace();
		}
		JFileChooser dialogue = new JFileChooser(repertoirecourant);
		dialogue.setFileFilter(new FileNameExtensionFilter("Fichiers texte", "txt"));
		int retour = dialogue.showOpenDialog(null);

		if (retour == JFileChooser.APPROVE_OPTION) {
		    this.fichierchoisi = dialogue.getSelectedFile();
		    this.dispose();
		    TableauVilles tab = new TableauVilles();
		    try {
				tab.setTableauvilledepFichier(this.fichierchoisi.getName());
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		    if (tab.getTypeCoordonnees().equals("GEO")) {
		    	PageTravail nmf = new PageTravail(tab);
		    }
		    else {
		    	PlanEuclidien nmf = new PlanEuclidien(tab);
		    }
		    
		} else {
		    // Optionnel : afficher un message ou ignorer
		    JOptionPane.showMessageDialog(this, "Erreur : " + "\nRéessayer", "Erreur", JOptionPane.ERROR_MESSAGE);
		}
//		PageTravail nmf = new PageTravail(this.fichierchoisi);
	}
	
	
	private void buttonToClicable(JButton bouton) {
		bouton.setFont(new Font("SansSerif", Font.BOLD, 14));
		bouton.setBorderPainted(false); // Retire les bordures
		bouton.setOpaque(false); // Fond transparent
		bouton.setBackground(Color.WHITE);
		bouton.setForeground(Color.BLUE); // Couleur type lien
		bouton.setCursor(new Cursor(Cursor.HAND_CURSOR)); //Curseur en forme de main
		
	}

	public JButton getOuvrir() {
		return ouvrir;
	}

	public void setOuvrir(JButton ouvrir) {
		this.ouvrir = ouvrir;
	}

	public JLabel getTitre() {
		return titre;
	}

	public void setTitre(JLabel titre) {
		this.titre = titre;
	}

}
