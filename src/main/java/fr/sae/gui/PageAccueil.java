package fr.sae.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.WindowConstants;

import fr.sae.app.FichiersRecents;
import fr.sae.gui.listeners.PageAccueilListeners;

@SuppressWarnings("serial")
public class PageAccueil extends JFrame {

	private static final String ACTION_1 = "SansSerif"; 
	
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
	private JList<String> recentFiles;
	private DefaultListModel<String> model;
	private transient FichiersRecents files;

	public PageAccueil() {
		this.setTitle("Page d'accueil");
		this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		this.setLayout(new BorderLayout());

		BufferedImage icon = null;
		try {
			icon = ImageIO.read(new File("src\\main\\resources\\images\\logoTest.png"));
		} catch (IOException e) {
			e.printStackTrace();
		}

		this.setIconImage(icon);
		this.initComposant();
		this.initMenu();
		new PageAccueilListeners(this);
		this.setMinimumSize(this.getPreferredSize());
		this.setLocationRelativeTo(null);
		this.setExtendedState(Frame.MAXIMIZED_BOTH);
		this.setVisible(true);

	}

	public void initComposant() {
		JLabel texteAgence;
		JLabel texteRecentFiles;
		// Initialisation de tous les composants
		this.ouvrir = new JButton("Ouvrir...");
		texteAgence = new JLabel("Agence des MOBILITES");
		this.titre = new JLabel("Recherche du plus court chemin");
		this.textAccueil = new JLabel("Fête Des Lumières");
		this.nouvFichier = new JButton("Nouveau fichier...");
		this.start = new JLabel("Commencer : ");
		this.recherche = new JButton("Rechercher mon fichier...");
		texteRecentFiles = new JLabel("Fichiers récents : ");
		this.model = new DefaultListModel<>();
		this.recentFiles = new JList<>(model);

		JScrollPane scrollPane = new JScrollPane(this.recentFiles);
		scrollPane.setPreferredSize(new Dimension(250, 150));
		scrollPane.setMinimumSize(new Dimension(150, 100));

		this.files = new FichiersRecents();

		files.getFichiers().forEach(file -> model.addElement(file.getName()));

		// modification des boutons en texte cliquable
		this.buttonToClicable(this.ouvrir);
		this.buttonToClicable(this.nouvFichier);
		this.buttonToClicable(this.recherche);

		// modification du texte
		texteAgence.setFont(new Font("Jokerman", Font.BOLD, 19));
		texteAgence.setForeground(Color.white);

		// Position des composants
		JPanel panneauButton = new JPanel(new GridBagLayout());
		GridBagConstraints gc = new GridBagConstraints();

		// ajout des boutons et labels
		gc.gridy = 0;
		gc.gridx = 0;
		gc.weightx = 1.0;
		gc.weighty = 1.0;
		gc.anchor = GridBagConstraints.WEST;
		this.titre.setFont(new Font(ACTION_1, Font.BOLD, 25));
		panneauButton.add(this.titre, gc);

		gc.gridy = 1;
		gc.insets = new Insets(5, 0, 13, 0);
		this.textAccueil.setFont(new Font(ACTION_1, Font.ITALIC, 20));
		panneauButton.add(this.textAccueil, gc);

		gc.gridy = 2;
		gc.insets = new Insets(0, 0, 10, 0);
		this.start.setFont(new Font(ACTION_1, Font.PLAIN, 18));
		panneauButton.add(this.start, gc);

		gc.gridy = 4;
		gc.insets = new Insets(0, 0, 0, 0);
		panneauButton.add(this.nouvFichier, gc);

		gc.gridy = 5;
		panneauButton.add(this.ouvrir, gc);

		gc.gridy = 6;
		panneauButton.add(this.recherche, gc);

		gc.insets = new Insets(20, 0, 5, 20);
		gc.gridy = 7;
		texteRecentFiles.setFont(new Font(ACTION_1, Font.PLAIN, 18));
		panneauButton.add(texteRecentFiles, gc);

		gc.insets = new Insets(10, 18, 10, 10);
		gc.gridy = 8;
		panneauButton.add(scrollPane, gc);

		scrollPane.setBorder(BorderFactory.createEmptyBorder());

		// Retirer bordure interne de la JList
		this.recentFiles.setBorder(BorderFactory.createEmptyBorder());

		// Appliquer ton boutonToClicable sur les éléments de la liste via renderer
		this.recentFiles.setCellRenderer(new DefaultListCellRenderer() {
			@Override
			public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected,
					boolean cellHasFocus) {
				JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected,
						cellHasFocus);
				label.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
				buttonToClicable(label);
				return label;
			}
		});

		Color fondFenetre = this.getBackground();
		recentFiles.setBackground(fondFenetre);

		// Centrer tout dans un wrapper
		JPanel wrapperCenter = new JPanel(new GridBagLayout());
		wrapperCenter.add(panneauButton);

		// Ajout dans panneau principal
		JPanel bandeau = new JPanel(new BorderLayout());
		bandeau.add(texteAgence, BorderLayout.WEST);
		BufferedImage image;
		try {
			image = ImageIO.read(new File("src\\main\\resources\\images\\logoTest.png"));
			JLabel imageLabel = new JLabel(new ImageIcon(image));
			imageLabel.setSize(new Dimension(100, 300));
			bandeau.add(imageLabel, BorderLayout.EAST);
		} catch (IOException e) {
			e.printStackTrace();
		}

		bandeau.setPreferredSize(new Dimension(50, 80));
		bandeau.setBackground(new Color(0xD44239));

		JPanel panneauPrinc = new JPanel(new BorderLayout());
		panneauPrinc.add(wrapperCenter, BorderLayout.CENTER);
		panneauPrinc.add(bandeau, BorderLayout.NORTH);

		this.add(panneauPrinc);
		this.pack();
	}

	private void initMenu() {
		JMenu fichier = new JMenu("Fichier");
		this.menu = new JMenuBar();
		this.nouv = new JMenuItem("Nouv Fichier...");
		this.quitter = new JMenuItem("Quitter");
		this.ouvrirMenu = new JMenuItem("Ouvrir Fichier...");
		fichier.add(this.nouv);
		fichier.add(this.ouvrirMenu);
		fichier.add(this.quitter);
		this.menu.add(fichier);
		this.setJMenuBar(menu);
	}

	private void buttonToClicable(JButton bouton) {
		bouton.setFont(new Font(ACTION_1, Font.BOLD, 14));
		bouton.setBorderPainted(false); // Retire les bordures
		bouton.setOpaque(false); // Fond transparent
		bouton.setBackground(Color.WHITE);
		bouton.setForeground(Color.BLUE); // Couleur type lien
		bouton.setCursor(new Cursor(Cursor.HAND_CURSOR)); // Curseur en forme de main

	}

	private void buttonToClicable(JLabel texte) {
		texte.setFont(new Font(ACTION_1, Font.BOLD, 14));
		texte.setOpaque(false); // Fond transparent
		texte.setBackground(Color.WHITE);
		texte.setForeground(Color.BLUE); // Couleur type lien
	}

	// Tous les getters des boutons utiles pour les tests et les Listeners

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

	public JList<String> getRecentFiles() {
		return recentFiles;
	}

	public void setRecentFiles(JList<String> recentFiles) {
		this.recentFiles = recentFiles;
	}

	public DefaultListModel<String> getModel() {
		return model;
	}

	public void setModel(DefaultListModel<String> model) {
		this.model = model;
	}

	public FichiersRecents getFiles() {
		return files;
	}

	public void setFiles(FichiersRecents files) {
		this.files = files;
	}

}
