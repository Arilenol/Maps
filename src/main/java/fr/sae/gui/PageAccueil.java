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

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;

import fr.sae.gui.Listeners.PageAccueilListeners;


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
		this.initMenu();
		new PageAccueilListeners(this);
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
		this.nouvFichier = new JButton("Nouveau fichier...");
		this.menu = new JMenuBar();
		this.nouv = new JMenuItem("Nouv Fichier...");
		this.quitter = new JMenuItem("Quitter");
		this.ouvrirMenu = new JMenuItem("Ouvrir Fichier...");
		this.start = new JLabel("Commencer : ");
		this.recherche = new JButton("Rechercher mon fichier...");

		// modification des boutons en texte cliquable
		this.buttonToClicable(this.ouvrir);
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
		gc.insets = new Insets(0, 0, 10, 0); 
		this.start.setFont(new Font("SansSerif", Font.PLAIN, 18)); 
		panneauButton.add(this.start, gc);


		gc.gridy = 4;
		gc.insets = new Insets(0, 0, 0, 0);		// pas de marge supplémentaire ici
		panneauButton.add(this.nouvFichier, gc);

		gc.gridy = 5;
		panneauButton.add(this.getOuvrir(), gc);
		
		gc.gridy = 6;
		panneauButton.add(this.recherche,gc);


		this.setJMenuBar(menu);
		panneauPrinc.add(panneauButton, BorderLayout.CENTER);

		this.add(panneauPrinc);
		this.pack();

	}
	
	private void initMenu() {
		JMenu fichier = new JMenu("Fichier");
		fichier.add(this.nouv);
		fichier.add(this.ouvrirMenu);
		fichier.add(this.quitter);
		this.menu.add(fichier);
	}
	
	private void buttonToClicable(JButton bouton) {
		bouton.setFont(new Font("SansSerif", Font.BOLD, 14));
		bouton.setBorderPainted(false); // Retire les bordures
		bouton.setOpaque(false); // Fond transparent
		bouton.setBackground(Color.WHITE);
		bouton.setForeground(Color.BLUE); // Couleur type lien
		bouton.setCursor(new Cursor(Cursor.HAND_CURSOR)); //Curseur en forme de main
		
	}
	
	//Tous les getters des boutons utiles pour les tests et les Listeners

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

	public JLabel getTextAccueil() {
		return textAccueil;
	}

	public JLabel getStart() {
		return start;
	}

	public JButton getNouvFichier() {
		return nouvFichier;
	}

	public JButton getRecherche() {
		return recherche;
	}

	public JMenuBar getMenu() {
		return menu;
	}

	public JMenuItem getNouv() {
		return nouv;
	}

	public JMenuItem getQuitter() {
		return quitter;
	}

	public JMenuItem getOuvrirMenu() {
		return ouvrirMenu;
	}

	public File getFichierchoisi() {
		return fichierchoisi;
	}

	public void setTextAccueil(JLabel textAccueil) {
		this.textAccueil = textAccueil;
	}

	public void setStart(JLabel start) {
		this.start = start;
	}

	public void setNouvFichier(JButton nouvFichier) {
		this.nouvFichier = nouvFichier;
	}

	public void setRecherche(JButton recherche) {
		this.recherche = recherche;
	}

	public void setMenu(JMenuBar menu) {
		this.menu = menu;
	}

	public void setNouv(JMenuItem nouv) {
		this.nouv = nouv;
	}

	public void setQuitter(JMenuItem quitter) {
		this.quitter = quitter;
	}

	public void setOuvrirMenu(JMenuItem ouvrirMenu) {
		this.ouvrirMenu = ouvrirMenu;
	}

	public void setFichierchoisi(File fichierchoisi) {
		this.fichierchoisi = fichierchoisi;
	}
		

}
