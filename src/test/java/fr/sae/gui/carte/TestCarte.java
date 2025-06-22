package fr.sae.gui.carte;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.util.Set;

import javax.swing.SwingUtilities;

import org.junit.Test;
import org.jxmapviewer.viewer.GeoPosition;

import fr.sae.app.TableauVilles;
import fr.sae.gui.carte.utils.MyWayPoint;

public class TestCarte {

	@Test
	public void testInitCarteComposants() throws Exception {
		SwingUtilities.invokeAndWait(() -> {
			TableauVilles tv = new TableauVilles();
			Carte carte = new CarteStub(tv);

			// Test de base d'une interface graphique, on vérifie que les composants
			// principaux sont bien créés
			
			assertNotNull(carte.getMapViewer());
			assertNotNull(carte.getTypecarte());
			assertNotNull(carte.getCmdAdd());
			assertNotNull(carte.getCmdClear());
			assertNotNull(carte.getCmdAddRandom());
			assertNotNull(carte.getListeVilles());
			assertNotNull(carte.getWaypoints());

			// Vérifie que la liste de villes est vide à l'init
			assertTrue(carte.getListeVilles().getTableauVille().isEmpty());

			// Vérifie que le type de carte par défaut est "Open Street" avec l'index
			assertEquals(0, carte.getTypecarte().getSelectedIndex());
			assertEquals("Open Street", carte.getTypecarte().getSelectedItem());

			// Change le type de carte et vérifie la modification
			carte.getTypecarte().setSelectedIndex(2);
			assertEquals(2, carte.getTypecarte().getSelectedIndex());
			assertEquals("Hybrid", carte.getTypecarte().getSelectedItem());
		});
	}

	@Test
	public void testAjoutWaypoint() throws Exception {
		SwingUtilities.invokeAndWait(() -> {
			TableauVilles tv = new TableauVilles();
			Carte carte = new CarteStub(tv);

			// Ajout manuel d'un waypoint
			MyWayPoint wp = new MyWayPoint("1", new org.jxmapviewer.viewer.GeoPosition(45.75, 4.85), carte::confirmerSuppression);
			Set<MyWayPoint> waypoints = carte.getWaypoints();
			int oldSize = waypoints.size();
			waypoints.add(wp);

			assertEquals(oldSize + 1, waypoints.size());
			assertTrue(waypoints.contains(wp));
		});
	}

	@Test
	public void testSetGeoPosition() throws Exception {
		SwingUtilities.invokeAndWait(() -> {
			TableauVilles tv = new TableauVilles();
			Carte carte = new CarteStub(tv);

			// Change la position centrale de la carte
			carte.setGeoPosition(48.85, 2.35); // Paris
			GeoPosition pos = carte.getMapViewer().getAddressLocation();
			assertEquals(48.85, pos.getLatitude(), 0.001);
			assertEquals(2.35, pos.getLongitude(), 0.001);
		});
	}
	
    @Test
    public void testSupprimerWaypoint() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            TableauVilles tv = new TableauVilles();
            Carte carte = new CarteStub(tv);

            assertTrue(carte.getListeVilles().getTableauVille().isEmpty());
            // Ajoute un waypoint
            MyWayPoint wp = new MyWayPoint("Test", new GeoPosition(43.6, 1.44),carte::confirmerSuppression);
            carte.getWaypoints().add(wp);
            assertTrue(carte.getWaypoints().contains(wp));

            // Supprime le waypoint
            carte.getWaypoints().remove(wp);
            assertFalse(carte.getWaypoints().contains(wp));
        });
    }
}