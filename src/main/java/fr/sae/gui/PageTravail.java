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
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JSplitPane;

import fr.sae.app.TableauVilles;
import fr.sae.app.Ville2D;
import fr.sae.app.Ville3D;
import fr.sae.gui.carte.Carte;
import fr.sae.gui.listeners.PageTravailListeners;
import fr.sae.gui.worksPanels.ActionPanel;
import fr.sae.gui.worksPanels.ResultatsPanel;
import fr.sae.gui.worksPanels.VillesPanel;

@SuppressWarnings("serial")
public class PageTravail extends JFrame {

	private static boolean isSaved = false;
	private transient TableauVilles listeVilles;

	private JMenuItem quitter;
	private JMenuItem ouvrirMenu;
	private JMenuItem enregistrer;
	private JMenuItem nouv;
	private JMenuItem imprimer;
	private JMenuItem documentation;
	private ActionPanel actionPanel;

	public PageTravail(TableauVilles tab) {
		this.listeVilles = tab;
		this.setTitle("Carte");
		this.setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
		this.setSize(1000, 700);

		this.initComposants();
		this.initMenu();
		new PageTravailListeners(this);
		this.setExtendedState(MAXIMIZED_BOTH);
		this.setVisible(true);
	}

	public void close() {
		dispose();
		System.exit(0);
	}

	private void initComposants() {

		BufferedImage icon = null;
		try {
			icon = ImageIO.read(new File("src\\main\\resources\\images\\logoTest.png"));
		} catch (IOException e) {
			e.printStackTrace();
		}
		this.setIconImage(icon);

		// Instancier une seule fois le bon plan 
		PlanItineraire plan;
		JPanel travailPanel;

		if ("GEO".equals(listeVilles.getTypeCoordonnees())) {
			Carte carte = new Carte(listeVilles); 
			carte.setMinimumSize(new Dimension(200, 200));
			plan = carte; // même référence
			travailPanel = carte; // pour le split
		} else {
			PlanEuclidien euc = new PlanEuclidien(listeVilles);
			plan = euc;
			travailPanel = euc;
		}

		// Panneau de gauche qui connaît le plan 
		ItineraireModel modele = new ItineraireModel();

		this.actionPanel   = new ActionPanel(listeVilles, plan, modele);

		// Panel “villes” + listener qui parle à la même instance 
		VillesPanel villesPanel = new VillesPanel(listeVilles);
		villesPanel.setBackground(new Color(0xD44239));

		villesPanel.getListe().addListSelectionListener(e -> {
			Object sel = villesPanel.getListe().getSelectedValue();
			if (plan instanceof Carte c && sel instanceof Ville3D v3d) {
				c.setGeoPosition(v3d.getLatitude(), v3d.getLongitude());
			} else if (plan instanceof PlanEuclidien pe && sel instanceof Ville2D v2d) {
				pe.pointSelectionnee(v2d.getId());
			}
		});
		
		ResultatsPanel res = new ResultatsPanel(modele);

		//  Résultats puis construction des splits 
		JSplitPane splitVertical = new JSplitPane(JSplitPane.VERTICAL_SPLIT, travailPanel, res);
		splitVertical.setResizeWeight(0.6);

		JSplitPane splitPartieDroite = new JSplitPane(JSplitPane.VERTICAL_SPLIT, actionPanel, villesPanel);
		splitPartieDroite.setResizeWeight(0.3);

		JSplitPane splitHorizontal = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, splitVertical, splitPartieDroite);
		splitHorizontal.setResizeWeight(0.95);

		getContentPane().add(splitHorizontal, BorderLayout.CENTER);
	}

	private void initMenu() {
		JMenuBar menu;
		// Création des menus principaux
		JMenu fichier = new JMenu("Fichier");
		JMenu aide = new JMenu("Aide");

		// Création de la barre de menu
		menu = new JMenuBar();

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
		menu.add(fichier);
		menu.add(aide);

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

	public static boolean isSaved() {
		return isSaved;
	}

	public static void setSaved(boolean saved) {
		isSaved = saved;
	}
	
	/**
	 * Crée un panneau contenant des boutons pour manipuler le plan euclidien
	 * @return JPanel contenant les boutons
	 */
	private JPanel createButtonPanel() {
		JPanel buttonPanel = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));
		buttonPanel.setBackground(new Color(240, 240, 240));
		JButton addPointButton = new javax.swing.JButton("Ajouter Point");
		JButton deletePointButton = new javax.swing.JButton("Supprimer Point");
		// Marge pour plus joli :)
		addPointButton.setMargin(new java.awt.Insets(5, 10, 5, 10));
		deletePointButton.setMargin(new java.awt.Insets(5, 10, 5, 10));
		
		// Actions des boutons
		addPointButton.addActionListener(e -> {
			// To DO
		});
		
		deletePointButton.addActionListener(e -> {
			// TO DO
		});
		
		buttonPanel.add(addPointButton);
		buttonPanel.add(deletePointButton);
		
		return buttonPanel;
	}



}
