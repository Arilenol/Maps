package fr.sae.gui.worksPanels;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.awt.Component;

import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;

import org.junit.Test;

import fr.sae.app.TableauVilles;
import fr.sae.app.Ville;
import fr.sae.app.Ville3D;
import fr.sae.gui.ItineraireModel;

public class TestResultatsPanel {

	   @Test
	    public void testInitResultatsPanel() throws Exception {
	        SwingUtilities.invokeAndWait(() -> {
	            ItineraireModel model = new ItineraireModel();
	            ResultatsPanel panel = new ResultatsPanel(model);

	            assertNotNull(panel);

	            // Vérifie la présence des labels principaux
	            boolean algoLabel = false, nbVillesLabel = false, distanceLabel = false;
	            for (Component comp : panel.getComponents()) {
	                if (comp instanceof JLabel label) {
	                    String txt = label.getText().toLowerCase();
	                    if (txt.contains("algo")) algoLabel = true;
	                    if (txt.contains("nombre de villes")) nbVillesLabel = true;
	                    if (txt.contains("distance totale")) distanceLabel = true;
	                }
	            }
	            assertTrue("Label algo utilisé absent", algoLabel);
	            assertTrue("Label nombre de villes absent", nbVillesLabel);
	            assertTrue("Label distance totale absent", distanceLabel);
	        });
	    }

	    @Test
	    public void testAffichageResultatApresMajModel() throws Exception {
	        SwingUtilities.invokeAndWait(() -> {
	            // Prépare un modèle et un panel
	            ItineraireModel model = new ItineraireModel();
	            ResultatsPanel panel = new ResultatsPanel(model);

	            // Prépare un chemin fictif
	            TableauVilles tab = new TableauVilles();
	            Ville v1 = new Ville3D(1, 0, 0);
	            Ville v2 = new Ville3D(2, 1, 1);
	            tab.ajouterVille(v1);
	            tab.ajouterVille(v2);

	            // Mets à jour le modèle
	            model.setResultat("TestAlgo", tab, 123);

	            // Vérifie que les labels sont mis à jour
	            boolean algoOk = false;
	            boolean nbVillesOk = false;
	            boolean distanceOk = false;
	            for (Component comp : panel.getComponents()) {
	                if (comp instanceof JLabel label) {
	                    String txt = label.getText();
	                    if (txt.contains("TestAlgo")) algoOk = true;
	                    if (txt.contains("2")) nbVillesOk = true; 
	                    if (txt.contains("123")) distanceOk = true;
	                }
	            }
	            assertTrue("Le label algo n'est pas mis à jour", algoOk);
	            assertTrue("Le label nombre de villes n'est pas mis à jour", nbVillesOk);
	            assertTrue("Le label distance n'est pas mis à jour", distanceOk);

	            // Vérifie que la liste d'ordre contient bien les villes
	            boolean listOk = false;
	            for (Component comp : panel.getComponents()) {
	                if (comp instanceof JScrollPane scroll) {
	                    JList<?> list = (JList<?>) scroll.getViewport().getView();
	                    if (list.getModel().getSize() == 2) {
	                        listOk = true;
	                        break;
	                    }
	                }
	            }
	            assertTrue("La liste d'ordre ne contient pas les bonnes villes", listOk);
	        });
	    }
}