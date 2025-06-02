package fr.sae.gui.Listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;

import fr.sae.app.TableauVilles;
import fr.sae.gui.PageAccueil;
import fr.sae.gui.PageTravail;
import fr.sae.gui.PlanEuclidien;
import fr.sae.gui.Recherche;

public class PageAccueilListeners implements ActionListener {

	private PageAccueil page;

	public PageAccueilListeners(PageAccueil maFenetre) {
		this.page = maFenetre;

		this.page.getQuitter().addActionListener(this);
		this.page.getOuvrirMenu().addActionListener(this);
		this.page.getOuvrir().addActionListener(this);
		this.page.getRecherche().addActionListener(this);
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
			this.page.setFichierchoisi(dialogue.getSelectedFile());
			this.page.dispose();
			TableauVilles tab = new TableauVilles();
			try {
				tab.setTableauvilledepFichier(this.page.getFichierchoisi().getName());
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			if (tab.getTypeCoordonnees().equals("GEO")) {
				PageTravail nmf = new PageTravail(tab);
			} else {
				PlanEuclidien nmf = new PlanEuclidien(tab);
			}

		} else {
			// Optionnel : afficher un message ou ignorer
			JOptionPane.showMessageDialog(page, "Erreur : " + "\nRéessayer", "Erreur", JOptionPane.ERROR_MESSAGE);
		}
//		PageTravail nmf = new PageTravail(this.fichierchoisi);
	}

}
