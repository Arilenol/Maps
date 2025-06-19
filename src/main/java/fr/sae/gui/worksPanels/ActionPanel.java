package fr.sae.gui.worksPanels;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagLayout;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JPanel;

@SuppressWarnings("serial")
public class ActionPanel extends JPanel {

	
	private JButton itineraire;
	private JButton compare;
	private JButton enregistrer;
	private JButton revenirAccueil;
	
	public ActionPanel() {
		this.setVisible(true);
		this.initComposants();
	}

	private void initComposants() {
		this.setLayout(new GridBagLayout());
		JPanel secondaire = new JPanel();
		secondaire.setLayout(new BoxLayout(secondaire, BoxLayout.Y_AXIS));
	    secondaire.add(Box.createVerticalGlue());
		
		this.itineraire = new JButton("Calculer Itinéraire");
		boutonEnCliquable(this.itineraire);
		secondaire.add(this.itineraire);
		
		this.compare = new JButton("Comparer les algorithmes");
		boutonEnCliquable(this.compare);
		secondaire.add(this.compare);
		
		this.enregistrer = new JButton("Enregistrer...");
		boutonEnCliquable(this.enregistrer);
		secondaire.add(this.enregistrer);
		
		this.revenirAccueil = new JButton("Revenir à l'accueil");
		boutonEnCliquable(this.revenirAccueil);
		secondaire.add(this.revenirAccueil);
		this.add(secondaire);
	}
	
	private void boutonEnCliquable(JButton bouton) {
		bouton.setBorderPainted(false);
		bouton.setContentAreaFilled(false);
		bouton.setFont(new Font("SansSerif", Font.ITALIC | Font.BOLD, 15));
		bouton.setForeground(Color.blue);
	}

	public JButton getCompare() {
		return compare;
	}
}
