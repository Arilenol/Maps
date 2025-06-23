package fr.sae.gui.worksPanels;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import javax.swing.SwingUtilities;

import org.junit.Test;

import fr.sae.app.TableauVilles;
import fr.sae.gui.ItineraireModel;
import fr.sae.gui.PlanItineraire;

public class TestActionPanel {

	@Test
	public void testInitActionPanel() throws Exception {
		SwingUtilities.invokeAndWait(() -> {
			TableauVilles tab = new TableauVilles();
			PlanItineraire plan = null; // Peut être mocké ou null si accepté
			ItineraireModel model = new ItineraireModel();

			ActionPanel panel = new ActionPanel(tab, plan, model);

			assertNotNull(panel);

			// Vérifie la présence des boutons principaux via les getters
			assertNotNull(panel.getItineraire());
			assertNotNull(panel.getCompare());
			assertNotNull(panel.getEnregistrer());
			assertNotNull(panel.getRevenirAccueil());
			assertNotNull(panel.getDistance());

			// Vérifie la présence du modèle de villes
			assertEquals(tab, panel.getListeVilles());
		});
	}

}
