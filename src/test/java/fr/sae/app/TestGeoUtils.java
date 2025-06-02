package fr.sae.app;

import static org.junit.Assert.*;

import org.junit.Test;

public class TestGeoUtils {

	@Test
	public void testDistanceVilles() throws Exception {
		TableauVilles listeVilles = new TableauVilles();

		try {
			listeVilles.setTableauvilledepFichier("test8");
		} catch (Exception e) {
			fail("Unexpected exeption while reading test8 file");
		}
				
		
		//Test des distances entre les Villes3D n°1 et n°2
		assertEquals(508,GeoUtils.convertirVers3D(listeVilles.getTableauVille3D().get(0),
				listeVilles.getTableauVille3D().get(1)),0);
		
		//Test des distances entre les Villes3D n°3 et n°4
		assertEquals(540,GeoUtils.convertirVers3D(listeVilles.getTableauVille3D().get(2),
				listeVilles.getTableauVille3D().get(3)),0);

	}

}
