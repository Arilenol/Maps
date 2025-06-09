package fr.sae.gui.Listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import fr.sae.gui.PageTravail;

public class PageTravailListeners implements ActionListener {

	private PageTravail mf;
	
	public PageTravailListeners(PageTravail mf) {
		this.mf = mf;
		
		mf.getQuitter().addActionListener(this);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		Object source = e;
		
		if (source == mf.getQuitter()) {
			mf.dispose();
		} else if (source == mf.getEnregistrer()) {
			//EN ATTENTE DE LA FONCTION
		} else if (source == mf.getNouv()) {
			//CREATION DE LA FENETRE
		}
		
	}

}
