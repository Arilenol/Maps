package fr.sae.gui;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import javax.swing.SwingUtilities;

import org.junit.Test;

import fr.sae.app.TableauVilles;

public class TestPlanEuclidien {

	@Test
	public void testInitPlanEuclidien() throws Exception {
	    SwingUtilities.invokeAndWait(() -> {
	        TableauVilles tab = new TableauVilles();
	        PlanEuclidien plan = new PlanEuclidien(tab);

	        // Vérification de base
	        assertNotNull(plan);

	        // On l’affiche
	        plan.setVisible(true);
	        assertTrue("Plan doit être visible après setVisible(true)", plan.isVisible());

	        // On le masque à nouveau
	        plan.setVisible(false);
	        assertFalse("Plan doit être invisible après setVisible(false)", plan.isVisible());
	    });
	}


}
