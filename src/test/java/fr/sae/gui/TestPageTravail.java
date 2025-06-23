package fr.sae.gui;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import java.lang.reflect.InvocationTargetException;

import javax.swing.SwingUtilities;

import org.junit.Test;

import fr.sae.app.TableauVilles;

public class TestPageTravail {

	@Test
	public void testInitPageTravail() {
		try {
			SwingUtilities.invokeAndWait(() -> {
				TableauVilles tab = new TableauVilles();
				tab.setTypeCoordonnees("EUC_2D");
				PageTravail fenetre = new PageTravail(tab);

				assertEquals("Carte", fenetre.getTitle());
				assertNotNull(fenetre.getJMenuBar());
				assertNotNull(fenetre.getQuitter());
				assertNotNull(fenetre.getOuvrirMenu());
				assertNotNull(fenetre.getEnregistrer());
				assertNotNull(fenetre.getNouv());
				assertNotNull(fenetre.getImprimer());
				assertNotNull(fenetre.getDocumentation());

				fenetre.dispose();
			});
		} catch (InvocationTargetException | InterruptedException e) {
			e.printStackTrace();
		}
	}

}
