package lancement;

import app.TableauVilles;
import app.Ville2D;
import app.Ville3D;
import vue.PageAccueil;

import java.util.Iterator;

import Error.Too_many_fields;
import app.Algo;

public class main {

	public static void main(String[] args) throws Exception {
		
		TableauVilles listeville = new TableauVilles();

		try {
			listeville.setTableauvilledepFichier(args[0]);
		} catch (Exception e) {
			throw e;
		}
		
		
		//Création de la page
		

		for (Ville2D ville : listeville.getTableauville()) {
			System.out.println(ville);
		}
//
//		for (int i = 0; i < 5; i++) {
//			for (int j = 0; j < 6; j++) {
//				Ville3D v1 = new Ville3D(listeville.getTableauville().get(i));
//				Ville3D v2 = new Ville3D(listeville.getTableauville().get(j));
//				System.out.print(Algo.convertirVers3D(v2, v1) + "\t");
//
//			}
//			System.out.println();
//		}
//
//		Ville3D v1 = new Ville3D(listeville.getTableauville().get(0));
//		Ville3D v2 = new Ville3D(listeville.getTableauville().get(10));
//		System.out.println(Algo.convertirVers3D(v2, v1));

	}

}
