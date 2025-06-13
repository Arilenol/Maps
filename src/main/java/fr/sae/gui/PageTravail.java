package fr.sae.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JSplitPane;

import fr.sae.app.TableauVilles;
import fr.sae.app.Ville3D;
import fr.sae.gui.Listeners.PageTravailListeners;
import fr.sae.gui.carte.Carte;

@SuppressWarnings("serial")
public class PageTravail extends JFrame {

	private TableauVilles tab;
	private JMenuBar menu;
	private JMenuItem quitter, ouvrirMenu, enregistrer, nouv, imprimer, documentation;   

	public PageTravail(TableauVilles tab) {
		this.tab = tab;
		this.setTitle("Carte");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setSize(1000, 700);

		this.initComposants();
		this.initMenu();
		new PageTravailListeners(this);
		this.setExtendedState(JFrame.MAXIMIZED_BOTH);
		this.setVisible(true);
	}

	private void initComposants() {
		// Panel fichiers à gauche
		JPanel fichiersPanel = new JPanel(new BorderLayout());
		fichiersPanel.add(new JLabel("Fichiers"), BorderLayout.NORTH);
		fichiersPanel.add(new JList<>(new String[] { "fichier1.txt", "itineraire.txt" }), BorderLayout.CENTER);
		fichiersPanel.setBackground(new Color(0xD44239));

		VillesPanel villesPanel = new VillesPanel(tab);
		villesPanel.setBackground(new Color(0xD44239));

		// JPanel qui dépend du type de fichier qu'on utilise
		JPanel travailPanel;
		if (tab.getTypeCoordonnees().equals("GEO")) {
			travailPanel = new Carte(tab);
			travailPanel.setMinimumSize(new Dimension(200,200));
		} else {
			travailPanel = new PlanEuclidien(tab);
		}
		
		villesPanel.getListe().addListSelectionListener(nom -> {
		    if (travailPanel instanceof Carte c) {
		        if (villesPanel.getListe().getSelectedValue() instanceof Ville3D ville) {
		        	c.setGeoPosition(ville.getLatitude(), ville.getLongitude());
		        }
		    } 
		});

		// Panel résultats des itinéraires
		JPanel resultatsPanel = new JPanel(new BorderLayout());
		resultatsPanel.setBackground(Color.LIGHT_GRAY);
		resultatsPanel.setSize(new Dimension(200,200));

		// Split vertical : Carte en haut, résultats en bas
		JSplitPane splitVertical = new JSplitPane(JSplitPane.VERTICAL_SPLIT, travailPanel, resultatsPanel);

		// 60% pour la carte
		splitVertical.setResizeWeight(0.6);

		JSplitPane splitPartieDroite = new JSplitPane(JSplitPane.VERTICAL_SPLIT, fichiersPanel, villesPanel);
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

	public JMenuItem getQuitter() {
		return quitter;
	}

	public void setQuitter(JMenuItem quitter) {
		this.quitter = quitter;
	}

	public JMenuItem getOuvrirMenu() {
		return ouvrirMenu;
	}

	public void setOuvrirMenu(JMenuItem ouvrirMenu) {
		this.ouvrirMenu = ouvrirMenu;
	}

	public JMenuItem getEnregistrer() {
		return enregistrer;
	}

	public void setEnregistrer(JMenuItem enregistrer) {
		this.enregistrer = enregistrer;
	}

	public JMenuItem getNouv() {
		return nouv;
	}

	public void setNouv(JMenuItem nouv) {
		this.nouv = nouv;
	}

	public JMenuItem getImprimer() {
		return imprimer;
	}

	public void setImprimer(JMenuItem imprimer) {
		this.imprimer = imprimer;
	}

	public JMenuItem getDocumentation() {
		return documentation;
	}

	public void setDocumentation(JMenuItem documentation) {
		this.documentation = documentation;
	}

}
