package fr.sae.app;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import java.util.List;

import org.junit.Test;

public class TestTableauVilles3D {
	
	@Test
	public void testImportation() throws Exception {
		
		TableauVilles listeVilles = new TableauVilles();

		try {
			listeVilles.setTableauvilledepFichier("test8");
		} catch (Exception e) {
			fail("Unexpected exeption while reading test8 file");
		}
		
		
		//Tester le nombre de ville dans test8
		assertEquals(16 ,listeVilles.getTableauVille().size());
		
		
		//Tester les coordonnées de certaines Villes3D de test8
		assertEquals(38.24,listeVilles.getTableauVille3D().get(0).getLongitude(), 0);
		assertEquals(20.42,listeVilles.getTableauVille3D().get(0).getLatitude(), 0);
		assertEquals(39.36,listeVilles.getTableauVille3D().get(15).getLongitude(), 0);
		assertEquals(19.56,listeVilles.getTableauVille3D().get(15).getLatitude(), 0);
		

	}

}
