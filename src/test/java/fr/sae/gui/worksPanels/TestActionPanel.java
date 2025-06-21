package fr.sae.gui.worksPanels;

import javax.swing.SwingUtilities;

import org.junit.Test;

import fr.sae.app.TableauVilles;

public class TestActionPanel {

	@Test
	public void testInitActionPanel() throws Exception {
		SwingUtilities.invokeAndWait(() -> {
			TableauVilles tab = new TableauVilles();
			/**
			 * EN CONSTRUCTION
			 */
//			ActionPanel panel = new ActionPanel(tab);
//
//			assertNotNull(panel);
//
//			// Vérifie la présence des boutons principaux
//			assertNotNull(panel.getItineraire());
//			assertNotNull(panel.getComparaison());
//			assertNotNull(panel.getSupprimer());
//			assertNotNull(panel.getAjouter());
		});
	}
}
