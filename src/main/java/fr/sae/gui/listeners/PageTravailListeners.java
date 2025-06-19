package fr.sae.gui.listeners;

import java.awt.Desktop;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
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
			if (mf.isSaved()) {
				mf.dispose();
			} else {
				messageErreurEnregistrement();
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

	private void messageErreurEnregistrement() {
		if (PageTravail.isSaved) {
			int result = JOptionPane.showConfirmDialog(mf,
					"Attention, vous n'avez pas enregistré.\nVoulez-vous vraiment quitter ?",
					"Confirmation de fermeture", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

			if (result == JOptionPane.YES_OPTION) {
				mf.dispose();
			}
		}
		else {
			mf.dispose();
		}
	}
}
