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
		
		for (int i = 0; i<5 ; i++) {
			for (int j = 0; j<6 ; j++) {
				System.out.print(GeoUtils.convertirVers3D(listeVilles.getTableauVille3D().get(i),
				listeVilles.getTableauVille3D().get(j))+ " ");
			}
			System.out.println();
			
		}
		
		
		//Test des distances entre les Villes3D n°1 et n°2
		assertEquals(508,GeoUtils.convertirVers3D(listeVilles.getTableauVille3D().get(0),
				listeVilles.getTableauVille3D().get(1)),0);
		
		//Test des distances entre les Villes3D n°6 et n°4
		assertEquals(979,GeoUtils.convertirVers3D(listeVilles.getTableauVille3D().get(3),
				listeVilles.getTableauVille3D().get(5)),0);

	}

}
