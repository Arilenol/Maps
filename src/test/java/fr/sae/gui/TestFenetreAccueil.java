package fr.sae.gui;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import java.awt.Color;

import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.SwingUtilities;

import org.junit.Test;

public class TestFenetreAccueil {
	@Test
	public void testInitComposant() throws Exception {
		SwingUtilities.invokeAndWait(() -> {
			PageAccueil fenetre = new PageAccueil(); 
			fenetre.initComposant();

			// Test boutons
			assertNotNull(fenetre.getOuvrir());
			assertEquals("Ouvrir...", fenetre.getOuvrir().getText());
			assertEquals(Color.BLUE, fenetre.getOuvrir().getForeground());

			// Test label titre
			assertNotNull(fenetre.getTitre());
			assertEquals("SPS", fenetre.getTitre().getText());
			
			// Test menu
			JMenuBar menu = fenetre.getJMenuBar();
			assertNotNull(menu);
			JMenu fichier = menu.getMenu(0);
			assertEquals("Fichier", fichier.getText());
			assertEquals("Nouv Fichier...", fichier.getItem(0).getText());
		});
	}
}
