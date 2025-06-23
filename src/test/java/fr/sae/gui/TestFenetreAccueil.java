package fr.sae.gui;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.awt.Color;

import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.SwingUtilities;

import org.junit.Test;

public class TestFenetreAccueil {
    @Test
    public void testInitComposant() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            PageAccueil fenetre = new PageAccueil();
            fenetre.initComposant();

            // Test boutons principaux
            assertNotNull(fenetre.getOuvrir());
            assertEquals("Ouvrir...", fenetre.getOuvrir().getText());
            assertEquals(Color.BLUE, fenetre.getOuvrir().getForeground());

            assertNotNull(fenetre.getNouvFichier());
            assertEquals("Nouveau fichier...", fenetre.getNouvFichier().getText());

            assertNotNull(fenetre.getRecherche());
            assertEquals("Rechercher mon fichier...", fenetre.getRecherche().getText());

            // Test label titre et texte d'accueil
            assertNotNull(fenetre.getTitre());
            assertEquals("Recherche du plus court chemin", fenetre.getTitre().getText());

            assertNotNull(fenetre.getTextAccueil());
            assertNotNull(fenetre.getTextAccueil().getText());
            assertTrue(fenetre.getTextAccueil().getText().equalsIgnoreCase("Fête Des Lumières"));

            // Test label start
            assertNotNull(fenetre.getStart());
            assertTrue(fenetre.getStart().getText().equalsIgnoreCase("Commencer : "));

            // Test menu bar et items
            JMenuBar menu = fenetre.getJMenuBar();
            assertNotNull(menu);
            JMenu fichier = menu.getMenu(0);
            assertNotNull(fichier);
            assertEquals("Fichier", fichier.getText());

            JMenuItem nouvItem = fichier.getItem(0);
            assertNotNull(nouvItem);
            assertEquals("Nouv Fichier...", nouvItem.getText());

            JMenuItem ouvrirItem = fichier.getItem(1);
            assertNotNull(ouvrirItem);
            assertEquals("Ouvrir Fichier...", ouvrirItem.getText());

            JMenuItem quitterItem = fichier.getItem(2);
            assertNotNull(quitterItem);
            assertEquals("Quitter", quitterItem.getText());

            // Test présence de la liste des fichiers récents si existante
            assertNotNull(fenetre.getRecentFiles());

            // Nettoyage
            fenetre.dispose();
        });
    }
}
