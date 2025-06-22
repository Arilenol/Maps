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
import java.awt.Insets;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.imageio.ImageIO;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSplitPane;
import javax.swing.SwingUtilities;

import fr.sae.app.TableauVilles;
import fr.sae.app.Ville2D;
import fr.sae.app.Ville3D;
import fr.sae.gui.carte.Carte;
import fr.sae.gui.listeners.PageTravailListeners;
import fr.sae.gui.worksPanels.ActionPanel;
import fr.sae.gui.worksPanels.ResultatsPanel;
import fr.sae.gui.worksPanels.VillesPanel;
import fr.sae.gui.dialogs.AjouterPoint;
import fr.sae.gui.dialogs.SupprimerPoint;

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

	// Ajout d'une variable membre pour référencer le VillesPanel
	private VillesPanel villesPanel;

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
			
			// Créer un panneau avec les boutons au-dessus du plan euclidien
			JPanel euclidienPanel = new JPanel(new BorderLayout());
			JPanel buttonPanel = createButtonPanel(euc);
			euclidienPanel.add(buttonPanel, BorderLayout.NORTH);
			euclidienPanel.add(euc, BorderLayout.CENTER);
			
			travailPanel = euclidienPanel;
		}

		// Panneau de gauche qui connaît le plan 
		ItineraireModel modele = new ItineraireModel();

		this.actionPanel   = new ActionPanel(listeVilles, plan, modele);

		// Panel "villes" + listener qui parle à la même instance 
		this.villesPanel = new VillesPanel(listeVilles);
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
	 * @param planEuclidien le plan euclidien à manipuler
	 * @return JPanel contenant les boutons
	 */
	private JPanel createButtonPanel(PlanEuclidien planEuclidien) {
		JPanel buttonPanel = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));
		buttonPanel.setBackground(new Color(240, 240, 240));
		JButton addPointButton = new JButton("Ajouter Point");
		JButton deletePointButton = new JButton("Supprimer Point");
		JButton randomPointButton = new JButton("Ajouter un point aleatoire");
		
		// Marge pour plus joli :)
		Insets buttonMargin = new Insets(5, 10, 5, 10);
		addPointButton.setMargin(buttonMargin);
		deletePointButton.setMargin(buttonMargin);
		randomPointButton.setMargin(buttonMargin);
		
		// Actions des boutons
		addPointButton.addActionListener(e -> ajouterPointManuellement(planEuclidien));
		deletePointButton.addActionListener(e -> supprimerPoints(planEuclidien));
		randomPointButton.addActionListener(e -> ajouterPointsAleatoires(planEuclidien));
		
		buttonPanel.add(addPointButton);
		buttonPanel.add(deletePointButton);
		buttonPanel.add(randomPointButton);
		
		return buttonPanel;
	}
	
	/**
	 * Ajoute un point manuellement via une boîte de dialogue
	 * @param planEuclidien Le plan euclidien
	 */
	private void ajouterPointManuellement(PlanEuclidien planEuclidien) {
		AjouterPoint dialog = new AjouterPoint(this, false);
		dialog.setLocationRelativeTo(this);
		dialog.setVisible(true);

		if (dialog.isConfirmed() && !Double.isNaN(dialog.getXCoordinate()) && !Double.isNaN(dialog.getYCoordinate())) {
			Ville2D nouvelleVille = new Ville2D(
				genererNouvelID(), 
				dialog.getXCoordinate(), 
				dialog.getYCoordinate()
			);
			
			try {
				ajouterVilleAuPlan(nouvelleVille, planEuclidien);
				afficherMessageSucces("Point ajouté avec succès", "Ajout réussi");
			} catch (Exception ex) {
				afficherMessageErreur("Erreur lors de l'ajout du point: " + ex.getMessage());
			}
		}
	}
	
	/**
	 * Supprime des points via une boîte de dialogue
	 * @param planEuclidien Le plan euclidien
	 */
	private void supprimerPoints(PlanEuclidien planEuclidien) {
		SupprimerPoint dialog = new SupprimerPoint(this, listeVilles);
		dialog.setVisible(true);
		List<Integer> pointsASupprimer = dialog.getRemainingPoints();
		
		if (!pointsASupprimer.isEmpty()) {
			for (Integer id : pointsASupprimer) {
				listeVilles.supprimerVille(id);
				VillesPanel.supprElementID(id);
				planEuclidien.EnleverPointEuc(id);
			}
			
			marquerModifie();
			afficherMessageSucces(
				pointsASupprimer.size() + " point(s) supprimé(s) avec succès",
				"Suppression réussie"
			);
		}
	}
	
	/**
	 * Ajoute des points aléatoires dans des limites spécifiées
	 * @param planEuclidien Le plan euclidien
	 */
	private void ajouterPointsAleatoires(PlanEuclidien planEuclidien) {
		// Demander le nombre de points
		String input = JOptionPane.showInputDialog(this, 
				"Combien de points souhaitez-vous générer?", 
				"Nombre de points aléatoires", 
				JOptionPane.QUESTION_MESSAGE);
		
		if (input == null || input.trim().isEmpty()) {
			return;
		}
		
		// Valider et convertir le nombre de points
		int nombrePoints;
		try {
			nombrePoints = Integer.parseInt(input.trim());
			if (nombrePoints <= 0) {
				afficherMessageErreur("Veuillez entrer un nombre positif.");
				return;
			}
		} catch (NumberFormatException ex) {
			afficherMessageErreur("Veuillez entrer un nombre valide.");
			return;
		}

		String xMaxStr = JOptionPane.showInputDialog(this, 
				"Entrez la valeur maximale pour X:", "1000");
		String yMaxStr = JOptionPane.showInputDialog(this, 
				"Entrez la valeur maximale pour Y:", "1000");
		
		// Convertir et valide les limites
		try {
			double xMax = Double.parseDouble(xMaxStr);
			double yMax = Double.parseDouble(yMaxStr);
			
			if (xMax <= 0 || yMax <= 0) {
				afficherMessageErreur("Les valeurs maximales doivent être positives.");
				return;
			}
			genererPointsAleatoires(nombrePoints, 0, xMax, 0, yMax, planEuclidien);
			
			// Afficher message de succès
			afficherMessageSucces(
				nombrePoints + " point(s) aléatoire(s) ajouté(s) avec succès\n" +
				"dans la zone X:[0," + xMax + "], Y:[0," + yMax + "]", 
				"Ajout réussi"
			);
			
		} catch (NumberFormatException ex) {
			afficherMessageErreur("Les limites doivent être des nombres valides.");
		}
	}
	
	/**
	 * Génère et ajoute des points aléatoires au plan
	 */
	private void genererPointsAleatoires(int nombrePoints, double xMin, double xMax, 
										double yMin, double yMax, PlanEuclidien planEuclidien) {
		// Créer une liste temporaire
		ArrayList<Ville2D> listeTemporaire = new ArrayList<>();
		if (!listeVilles.getTableauVille2D().isEmpty()) {
			listeTemporaire.addAll(listeVilles.getTableauVille2D());
		}
		
		int tailleInitiale = listeTemporaire.size();
		
		// Générer les points
		fr.sae.app.utils.CoordoneesAleatoires.CoordoneesAleatoires2DListeLimites(
				listeTemporaire, nombrePoints, xMin, xMax, yMin, yMax);
		
		// Ajouter les points au plan
		for (int i = tailleInitiale; i < listeTemporaire.size(); i++) {
			Ville2D villeGeneree = listeTemporaire.get(i);
			Ville2D nouvelleVille = new Ville2D(genererNouvelID(), villeGeneree.getX(), villeGeneree.getY());
			
			try {
				ajouterVilleAuPlan(nouvelleVille, planEuclidien);
			} catch (Exception ex) {
				afficherMessageErreur("Erreur lors de l'ajout du point aléatoire: " + ex.getMessage());
			}
		}
	}
	
	/**
	 * Génère un nouvel ID unique pour une ville
	 * @return Le nouvel ID
	 */
	private Integer genererNouvelID() {
		if (listeVilles.getTableauVille().isEmpty()) {
			return 1;
		} else {
			return listeVilles.getTableauVille2D().getLast().getId() + 1;
		}
	}
	
	/**
	 * Ajoute une ville au plan et aux structures de données associées
	 * @param ville La ville à ajouter
	 * @param planEuclidien Le plan euclidien
	 * @throws Exception Si une erreur survient lors de l'ajout
	 */
	private void ajouterVilleAuPlan(Ville2D ville, PlanEuclidien planEuclidien) throws Exception {
		listeVilles.ajouterVille(ville);
		VillesPanel.getModel().addElement(ville);
		planEuclidien.ajouterPoint(ville);
		marquerModifie();
	}
	
	/**
	 * Marque le document comme modifié
	 */
	private void marquerModifie() {
		if (!isSaved) {
			isSaved = true;
		}
	}
	
	/**
	 * Affiche un message d'erreur
	 * @param message Le message d'erreur à afficher
	 */
	private void afficherMessageErreur(String message) {
		JOptionPane.showMessageDialog(this, message, "Erreur", JOptionPane.ERROR_MESSAGE);
	}
	
	/**
	 * Affiche un message de succès
	 * @param message Le message à afficher
	 * @param titre Le titre de la boîte de dialogue
	 */
	private void afficherMessageSucces(String message, String titre) {
		JOptionPane.showMessageDialog(this, message, titre, JOptionPane.INFORMATION_MESSAGE);
	}
}
