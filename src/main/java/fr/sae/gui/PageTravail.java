package fr.sae.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JSplitPane;

import fr.sae.app.TableauVilles;
import fr.sae.app.Ville3D;
import fr.sae.gui.carte.Carte;
import fr.sae.gui.listeners.PageTravailListeners;
import fr.sae.gui.worksPanels.ActionPanel;
import fr.sae.gui.worksPanels.ResultatsPanel;
import fr.sae.gui.worksPanels.VillesPanel;
import fr.sae.gui.dialogs.ComparerAlgorithmes;

@SuppressWarnings("serial")
public class PageTravail extends JFrame {

	public static boolean isSaved = false;
	private TableauVilles tab;
	private JMenuBar menu;
	private JMenuItem quitter;
	private JMenuItem ouvrirMenu;
	private JMenuItem enregistrer;
	private JMenuItem nouv;
	private JMenuItem imprimer;
	private JMenuItem documentation;
	private ActionPanel actionPanel; // Ajout d'une référence à ActionPanel

	public PageTravail(TableauVilles tab) {
		this.tab = tab;
		this.setTitle("Carte");
		this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		this.setSize(1000, 700);

		this.initComposants();
		this.initMenu();
		new PageTravailListeners(this);
		this.setExtendedState(JFrame.MAXIMIZED_BOTH);
		this.setVisible(true);
	}

	private void initComposants() {
		// Initialisation de l'icone de l'application
		BufferedImage icon = null;
		try {
			icon = ImageIO.read(new File("src\\main\\resources\\images\\logoTest.png"));
		} catch (IOException e) {
			e.printStackTrace();
		}
		this.setIconImage(icon);
		// Panel fichiers à gauche
		this.actionPanel = new ActionPanel();

		VillesPanel villesPanel = new VillesPanel(tab);
		villesPanel.setBackground(new Color(0xD44239));

		// JPanel qui dépend du type de fichier qu'on utilise
		JPanel travailPanel;
		if (tab.getTypeCoordonnees().equals("GEO")) {
			travailPanel = new Carte(tab);
			travailPanel.setMinimumSize(new Dimension(200, 200));
		} else {
			travailPanel = new PlanEuclidien(tab);
		}

		villesPanel.getListe().addListSelectionListener(nom -> {
			if (travailPanel instanceof Carte c && villesPanel.getListe().getSelectedValue() instanceof Ville3D ville) {
				c.setGeoPosition(ville.getLatitude(), ville.getLongitude());
			}

		});

		// Panel résultats des itinéraires
		ResultatsPanel resultatsPanel = new ResultatsPanel(tab);
		resultatsPanel.setSize(new Dimension(200, 200));

		// Split vertical : Carte en haut, résultats en bas
		JSplitPane splitVertical = new JSplitPane(JSplitPane.VERTICAL_SPLIT, travailPanel, resultatsPanel);

		// 60% pour la carte
		splitVertical.setResizeWeight(0.6);

		JSplitPane splitPartieDroite = new JSplitPane(JSplitPane.VERTICAL_SPLIT, actionPanel, villesPanel);
		splitPartieDroite.setResizeWeight(0.3);

		// Split horizontal : Fichiers à gauche, carte+résultats à droite
		JSplitPane splitHorizontal = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, splitVertical, splitPartieDroite);

		// 20% pour les fichiers et villes sélectionnées
		splitHorizontal.setResizeWeight(0.95);

		getContentPane().add(splitHorizontal, BorderLayout.CENTER);

	}

	private void initMenu() {
		// Création des menus principaux
		JMenu fichier = new JMenu("Fichier");
		JMenu aide = new JMenu("Aide");
		JMenu algorithmes = new JMenu("Algorithmes"); // Nouveau menu pour les algorithmes

		// Création de la barre de menu
		this.menu = new JMenuBar();

		// Création des items de menu

		// Fichier
		this.nouv = new JMenuItem("Nouveau Fichier...");
		this.ouvrirMenu = new JMenuItem("Ouvrir Fichier...");
		this.enregistrer = new JMenuItem("Enregistrer");
		this.imprimer = new JMenuItem("Imprimer");
		this.quitter = new JMenuItem("Quitter");

		// Aide
		this.documentation = new JMenuItem("Documentation");

		// Construction du menu "Fichier"
		fichier.add(this.nouv);
		fichier.addSeparator();

		fichier.add(this.ouvrirMenu);
		fichier.add(this.enregistrer);
		fichier.addSeparator();

		fichier.add(this.imprimer);
		fichier.addSeparator();

		fichier.add(this.quitter);


		// Construction du menu "Aide"
		aide.add(this.documentation);

		// Ajout des menus à la barre de menu
		this.menu.add(fichier);
		this.menu.add(algorithmes); // Ajout du nouveau menu
		this.menu.add(aide);

		// Intégration de la barre dans la fenêtre
		this.setJMenuBar(menu);
	}

	public void imprimerFenetre() {
		PrinterJob job = PrinterJob.getPrinterJob();
		job.setJobName("Impression Page de travail");

		job.setPrintable(new Printable() {
			@Override
			public int print(Graphics g, PageFormat pf, int pageIndex) throws PrinterException {
				if (pageIndex > 0) {
					return NO_SUCH_PAGE;
				}

				Graphics2D g2d = (Graphics2D) g;
				g2d.translate(pf.getImageableX(), pf.getImageableY());

				getContentPane().printAll(g);

				return PAGE_EXISTS;
			}
		});

		boolean accepte = job.printDialog();
		if (accepte) {
			try {
				job.print();
			} catch (PrinterException ex) {
				ex.printStackTrace();
			}
		}
	}

	public void ouvrirComparaisonAlgorithmes() {
		ComparerAlgorithmes dialog = new ComparerAlgorithmes(this, true);
		boolean[] algorithmes = dialog.getAlgorithmesSelectionnes();
		// Utiliser les résultats de la sélection ici
	}

	public JMenuItem getQuitter() {
		return quitter;
	}

	public JMenuItem getOuvrirMenu() {
		return ouvrirMenu;
	}

	public JMenuItem getEnregistrer() {
		return enregistrer;
	}

	public JMenuItem getNouv() {
		return nouv;
	}

	public JMenuItem getImprimer() {
		return imprimer;
	}

	public JMenuItem getDocumentation() {
		return documentation;
	}

	public ActionPanel getActionPanel() {
		return actionPanel;
	}

	public boolean isSaved() {
		return isSaved;
	}

	public void setSaved(boolean isSaved) {
		this.isSaved = isSaved;
	}

	
	
}
