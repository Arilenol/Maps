package fr.sae;

import javax.swing.SwingUtilities;

import fr.sae.gui.PageAccueil;

public class visuel {

	public static void main(String[] args) {
		 SwingUtilities.invokeLater(() -> {
			 PageAccueil mf = new PageAccueil();
		 });
		

	}

}
