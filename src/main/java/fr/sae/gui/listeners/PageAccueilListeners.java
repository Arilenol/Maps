package fr.sae.gui.listeners;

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
import fr.sae.gui.PageTravail;
import fr.sae.gui.dialogs.ChoixFichierDialog;
import fr.sae.gui.utils.RechercheDialog;

public class PageAccueilListeners implements ActionListener {

	private final PageAccueil page;

	public PageAccueilListeners(PageAccueil maFenetre) {
		this.page = maFenetre;

		page.getQuitter().addActionListener(this);
		page.getNouv().addActionListener(this);
		page.getNouvFichier().addActionListener(this);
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
			new RechercheDialog(page);
		} else if (source == page.getNouv() || (source == page.getNouvFichier())) {
			ChoixFichierDialog mf = new ChoixFichierDialog(page);
			mf.setVisible(true);
			
			TableauVilles tab = new TableauVilles();
			if (mf.getChoixEuc().isSelected()) {
				tab.setTypeCoordonnees("EUC");
				new PageTravail(tab);
				page.dispose();
			} else if (mf.getChoixGeo().isSelected()) {
				tab.setTypeCoordonnees("GEO");
				new PageTravail(tab);
				page.dispose();
			}
			else {
				JOptionPane.showMessageDialog(page, "Aucun choix effectué", "Erreur", JOptionPane.ERROR_MESSAGE);
			}
			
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
					tab.setTableauVillesDepFichier(nomFichier);
				} catch (Exception ex) {
					ex.printStackTrace();
					return;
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
				new PageTravail(tab);
				page.dispose();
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
				tab.setTableauVillesDepFichier(fichierChoisi);
			} catch (Exception e) {
				e.printStackTrace();
				return;
			}
			page.getFiles().ajouterFichier(fichierChoisi);
			page.getFiles().sauvegarderDansFichier();
			new PageTravail(tab);
			page.dispose();
		} else {
			JOptionPane.showMessageDialog(page, "Erreur : \nRéessayer", "Erreur", JOptionPane.ERROR_MESSAGE);
		}
	}
}
