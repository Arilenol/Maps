package fr.sae.gui.listeners;

import java.awt.Desktop;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import java.io.File;
import java.io.IOException;

import javax.swing.JOptionPane;

import fr.sae.app.TableauVilles;
import fr.sae.gui.PageTravail;
import fr.sae.gui.dialogs.ChoixFichier;

public class PageTravailListeners implements ActionListener {

	private PageTravail mf;

	public PageTravailListeners(PageTravail mf) {
		this.mf = mf;

		mf.getNouv().addActionListener(this);
		mf.getQuitter().addActionListener(this);
		mf.getImprimer().addActionListener(this);
		mf.getDocumentation().addActionListener(this);

		mf.addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				messageErreurEnregistrement();
			}
		});
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Object source = e.getSource();
		if (source == mf.getQuitter()) {
			if (PageTravail.isSaved()) {
				messageErreurEnregistrement();
			} else {
				mf.close();
			}
		} else if (source == mf.getEnregistrer()) {
			// EN ATTENTE DE LA FONCTION faire changer IsSaved aussi
		} else if (source == mf.getNouv()) {
			ChoixFichier monChoix = new ChoixFichier(mf);
			monChoix.setVisible(true);
			TableauVilles tab = new TableauVilles();
			if (monChoix.getChoixEuc().isSelected()) {
				tab.setTypeCoordonnees("EUC");
				new PageTravail(tab);
			} else if (monChoix.getChoixGeo().isSelected()) {
				tab.setTypeCoordonnees("GEO");
				new PageTravail(tab);
			}
		} else if (source == mf.getDocumentation()) {
			this.ouvrirDoc();
		} else if (source == mf.getImprimer()) {
			imprimerFenetre();
		}
	}

	private void messageErreurEnregistrement() {
		if (PageTravail.isSaved()) {
			int result = JOptionPane.showConfirmDialog(mf,
					"Attention, vous n'avez pas enregistré.\nVoulez-vous vraiment quitter ?",
					"Confirmation de fermeture", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

			if (result == JOptionPane.YES_OPTION) {
				mf.close();
			}
		} else {
			mf.close();
		}
	}

	// Méthode pour ouvrir la boîte de dialogue de comparaison
//	private void ouvrirComparaisonAlgorithmes() {
//		ComparerAlgorithmes dialog = new ComparerAlgorithmes(mf, true);
//
//		// Récupérer les algorithmes sélectionnés
//		boolean[] algorithmes = dialog.getAlgorithmesSelectionnes();
//
//		// Exploiter les résultats de la sélection
//		if (algorithmes != null && algorithmes.length >= 4) {
//			StringBuilder resultats = new StringBuilder("Comparaison des algorithmes sélectionnés:\n");
//
//			if (algorithmes[0])
//				resultats.append("- Algorithme Circuit Aléatoire\n");
//			if (algorithmes[1])
//				resultats.append("- Algorithme par insertion\n");
//			if (algorithmes[2])
//				resultats.append("- Algorithme Glouton\n");
//			if (algorithmes[3])
//				resultats.append("- Algorithme personnel\n");
//
//			// Afficher les résultats ou les utiliser pour lancer la comparaison
//			System.out.println(resultats.toString());
//		}
//	}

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

				mf.getContentPane().printAll(g);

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

	private void ouvrirDoc() {
		File htmlFile = new File("src/documentation/help.html");
		if (htmlFile.exists()) {
			try {
				Desktop.getDesktop().browse(htmlFile.toURI());
			} catch (IOException e1) {
				e1.printStackTrace();
			}
		}
	}
}
