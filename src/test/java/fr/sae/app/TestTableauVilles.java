package fr.sae.app;

import org.junit.Test;

public class TestTableauVilles {
	
	@Test
	public void testImportation() throws Exception {
		
		TableauVilles listeville = new TableauVilles();

		try {
			listeville.setTableauvilledepFichier("test8");
		} catch (Exception e) {
			throw e;
		}
		
		
		//Création de la page
		

		for (Ville3D ville : listeville.getTableauVille3D()) {
			System.out.println(ville);
		}

		for (int i = 0; i < 5; i++) {
			for (int j = 0; j < 6; j++) {
				Ville3D v1 = listeville.getTableauVille3D().get(i);
				Ville3D v2 = listeville.getTableauVille3D().get(j);
				System.out.print(GeoUtils.convertirVers3D(v2, v1) + "\t");

			}
			System.out.println();
		}


	}

}
