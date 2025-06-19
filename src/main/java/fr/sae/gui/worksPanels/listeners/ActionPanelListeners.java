package fr.sae.gui.worksPanels.listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import fr.sae.gui.PageAccueil;
import fr.sae.gui.worksPanels.ActionPanel;

public class ActionPanelListeners implements ActionListener {

	private final ActionPanel monPanneau;
	
	public ActionPanelListeners(ActionPanel panneau) {
		this.monPanneau = panneau;	
		
		this.monPanneau.getCompare().addActionListener(this);
		this.monPanneau.getItineraire().addActionListener(this);
		this.monPanneau.getEnregistrer().addActionListener(this);
		this.monPanneau.getRevenirAccueil().addActionListener(this);
	}
	
	
	@Override
	public void actionPerformed(ActionEvent e) {
		Object source = e.getSource();
		
		if (source ==this.monPanneau.getRevenirAccueil()) {
			JFrame parent = (JFrame) SwingUtilities.getWindowAncestor(this.monPanneau);
			new PageAccueil();
			parent.dispose();
			
		}
		
	}

}
