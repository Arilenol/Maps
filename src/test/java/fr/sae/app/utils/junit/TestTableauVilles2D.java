package fr.sae.app.utils.junit;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import fr.sae.app.TableauVilles;

public class TestTableauVilles2D {
	@Test
	public void testImportation() {

		TableauVilles listeVilles = new TableauVilles();

		try {
			listeVilles.setTableauVillesDepFichier("test1");
		} catch (Exception e) {
			fail("Unexpected exeption while reading test8 file");
		}

		// Tester le nombre de ville dans test1
		assertEquals(5, listeVilles.getTableauVille().size());

		// Tester les coordonnées de certaines Villes2D de test1
		assertEquals(3600, listeVilles.getTableauVille2D().get(0).getX(), 0);
		assertEquals(2300, listeVilles.getTableauVille2D().get(0).getY(), 0);
		assertEquals(5608, listeVilles.getTableauVille2D().get(4).getX(), 0);
		assertEquals(7103, listeVilles.getTableauVille2D().get(4).getY(), 0);

	}
}
