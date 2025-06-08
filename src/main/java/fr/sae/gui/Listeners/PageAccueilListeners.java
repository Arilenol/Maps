package fr.sae.gui.Listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.IOException;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;

import fr.sae.app.TableauVilles;
import fr.sae.gui.PageAccueil;
import fr.sae.gui.PlanEuclidien;
import fr.sae.gui.Recherche;
import fr.sae.gui.carte.Carte;

public class PageAccueilListeners implements ActionListener {

	private final PageAccueil page;

	public PageAccueilListeners(PageAccueil maFenetre) {
		this.page = maFenetre;

		page.getQuitter().addActionListener(this);
		page.getOuvrirMenu().addActionListener(this);
		page.getOuvrir().addActionListener(this);
		page.getRecherche().addActionListener(this);
		initEcouteursList();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Object source = e.getSource();

		if (source == page.getQuitter()) {
			page.dispose();
		} else if (source == page.getOuvrirMenu() || source == page.getOuvrir()) {
			ouvrirFichierDepuisBouton();
		} else if (source == page.getRecherche()) {
			new Recherche();
		}
	}

	private void initEcouteursList() {
		page.getRecentFiles().addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (e.getClickCount() != 2)
					return;

				String nomFichier = page.getRecentFiles().getSelectedValue();
				if (nomFichier == null)
					return;

				TableauVilles tab = new TableauVilles();
				try {
					tab.setTableauvilledepFichier(nomFichier);
				} catch (Exception ex) {
					ex.printStackTrace();
					return;
				}

				if ("GEO".equals(tab.getTypeCoordonnees())) {
					new Carte(tab);
				} else {
					new PlanEuclidien(tab);
				}

				File fichierTrouve = null;
				for (File file : page.getFiles().getFichiers()) {
					if (file.getName().endsWith(nomFichier)) {
						fichierTrouve = file;
					}
				}

				page.setFichierchoisi(fichierTrouve);
				page.getFiles().ajouterFichier(fichierTrouve);
				page.getFiles().sauvegarderDansFichier();
			}
		});
	}

	private void ouvrirFichierDepuisBouton() {
		File repertoireCourant;
		try {
			repertoireCourant = new File(".").getCanonicalFile();
		} catch (IOException e) {
			e.printStackTrace();
			return;
		}

		JFileChooser chooser = new JFileChooser(repertoireCourant);
		chooser.setFileFilter(new FileNameExtensionFilter("Fichiers texte", "txt"));
		int retour = chooser.showOpenDialog(null);

		if (retour == JFileChooser.APPROVE_OPTION) {
			File fichierChoisi = chooser.getSelectedFile();
			page.setFichierchoisi(fichierChoisi);
			page.dispose();

			TableauVilles tab = new TableauVilles();
			try {
				tab.setTableauvilledepFichier(fichierChoisi.getName());
			} catch (Exception e) {
				e.printStackTrace();
				return;
			}

			if ("GEO".equals(tab.getTypeCoordonnees())) {
				new Carte(tab);
			} else {
				new PlanEuclidien(tab);
			}

			page.getFiles().ajouterFichier(fichierChoisi);
			page.getFiles().sauvegarderDansFichier();

		} else {
			JOptionPane.showMessageDialog(page, "Erreur : \nRéessayer", "Erreur", JOptionPane.ERROR_MESSAGE);
		}
	}
}
