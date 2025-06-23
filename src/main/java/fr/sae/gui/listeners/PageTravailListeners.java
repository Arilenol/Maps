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
import fr.sae.app.utils.GenerationFichier;
import fr.sae.gui.PageTravail;
import fr.sae.gui.dialogs.ChoixFichierDialog;
import fr.sae.gui.dialogs.EnregistrerDialog;
import fr.sae.gui.dialogs.EnregistrerDialog.TypeEnregistrement;

public class PageTravailListeners implements ActionListener {

	private PageTravail mf;

	public PageTravailListeners(PageTravail mf) {
		this.mf = mf;

		mf.getNouv().addActionListener(this);
		mf.getQuitter().addActionListener(this);
		mf.getImprimer().addActionListener(this);
		mf.getDocumentation().addActionListener(this);
		mf.getEnregistrer().addActionListener(this);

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
			enregistrer();
		} else if (source == mf.getNouv()) {
			ChoixFichierDialog monChoix = new ChoixFichierDialog(mf);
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

	/**
	 * Ouvre la boite de dialogue pour enregistrer son fichier
	 */
	private void enregistrer() {
		EnregistrerDialog enregistre = new EnregistrerDialog(mf);
		enregistre.setVisible(true);
		TypeEnregistrement typeEnregistrement = enregistre.getChoix();
		String chemin = enregistre.getChemin().getText();
		if (typeEnregistrement!= null) {
			try {
				GenerationFichier.enregistrerFichier(chemin, mf.getListeVilles(), typeEnregistrement.toString());
			} catch (IOException e1) {
				e1.printStackTrace();
			}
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
