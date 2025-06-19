package fr.sae;

import javax.swing.SwingUtilities;
import fr.sae.gui.PageAccueil;

public class Lancement {

	public static void main(String[] args) {
		 SwingUtilities.invokeLater(() -> {
			 PageAccueil mf = new PageAccueil();
		 });
		
		
		
//		TableauVilles listeVilles = new TableauVilles();
//
//		try {
//			listeVilles.setTableauVillesDepFichier("test8");
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		
//		
//		for (int i = 0; i < 12; i++) {
//			for (int j = 0; j < 12; j++) {
//				
//				System.out.print(GeoUtils.convertirVers3D(listeVilles.getTableauVille3D().get(i),
//						listeVilles.getTableauVille3D().get(j)) + "\t");
//			}
//			System.out.println();
//		}
	}

}
