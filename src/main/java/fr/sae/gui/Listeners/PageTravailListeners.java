package fr.sae.gui.Listeners;

import java.awt.Desktop;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;

import fr.sae.app.TableauVilles;
import fr.sae.gui.PageTravail;
import fr.sae.gui.dialogs.ChoixFichier;

public class PageTravailListeners implements ActionListener {

	private PageTravail mf;

	public PageTravailListeners(PageTravail mf) {
		this.mf = mf;

		mf.getQuitter().addActionListener(this);
		mf.getNouv().addActionListener(this);
		mf.getDocumentation().addActionListener(this);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Object source = e.getSource();

		if (source == mf.getQuitter()) {
			mf.dispose();
		} else if (source == mf.getEnregistrer()) {
			// EN ATTENTE DE LA FONCTION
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

}
