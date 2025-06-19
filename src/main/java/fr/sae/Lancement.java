package fr.sae;

import javax.swing.SwingUtilities;
import fr.sae.gui.PageAccueil;

public class Lancement {

	public static void main(String[] args) {
		 SwingUtilities.invokeLater(PageAccueil::new);
	}

}
