package fr.sae;

import java.util.logging.Logger;

import javax.swing.SwingUtilities;

import fr.sae.gui.PageAccueil;

public class Lancement {

	private static final Logger LOGGER = Logger.getLogger(Lancement.class.getName());

	public static void main(String[] args) {
		SwingUtilities.invokeLater(PageAccueil::new);

//		File dossier = new File("src/test/ressources/");
//		File[] fichiers = dossier.listFiles();
//
//		if (fichiers == null) {
//			LOGGER.severe("Le répertoire est introuvable ou vide.");
//			return;
//		}
//
//		File fichierCSV = new File("resultatsCircuit/resultatsX_Y.csv");
//
//		try (PrintWriter writer = new PrintWriter(new FileWriter(fichierCSV))) {
//			writer.println("NomFichier;longueurCircuitAlgoGlouton;longueurCircuitAlgoInsertion;meilleurLongueur");
//			for (File fichier : fichiers) {
//				TableauVilles tab = new TableauVilles();
//				tab.setTableauVillesDepFichier(fichier);
//				
//				AlgoGloutonUniversel algo = new AlgoGloutonUniversel(tab);
//				double longueurCircuit = algo.getDistanceTotale();
//				TableauVilles tab2 = new TableauVilles();
//				tab2.setTableauVillesDepFichier(fichier);
//				AlgoInsert algoBis = new AlgoInsert(tab2);
//				double longueurCircuitBis = algoBis.getDistanceTotale();
//				double meilleureLongueur = Double.NaN;
//				if (longueurCircuit > longueurCircuitBis) {
//					meilleureLongueur = longueurCircuitBis;
//				} else {
//					meilleureLongueur = longueurCircuit;
//				}
//				if (fichier.isFile()) {
//					writer.printf("%s;%.2f;%.2f;%.2f%n", fichier.getName(), longueurCircuit, longueurCircuitBis,
//							meilleureLongueur);
//				}
//			}
//			LOGGER.info("Ajout terminé dans le fichier resultat.csv");
//			LOGGER.info("Ajout dans : " + fichierCSV.getAbsolutePath());
//		} catch (IOException e) {
//			LOGGER.severe("Erreur lors de l'écriture dans le fichier CSV : " + e.getMessage());
//		}
//
//		int compteur = 1;
//		for (File fichier : fichiers) {
//			if (!fichier.isFile())
//				continue; // On vérifie d'abord que c'est un fichier
//
//			File fichierTxt = new File("resultatsCircuit/voyage" + compteur + ".txt");
//			TableauVilles tab = new TableauVilles();
//
//			try {
//				tab.setTableauVillesDepFichier(fichier);
//			} catch (IOException e) {
//				e.printStackTrace();
//				continue; // On passe au fichier suivant en cas d'erreur de lecture
//			}
//
//			try (PrintWriter writer = new PrintWriter(new FileWriter(fichierTxt))) {
//				AlgoGloutonUniversel algoGlouton = new AlgoGloutonUniversel(tab);
//				double longueurCircuitGlouton = algoGlouton.getDistanceTotale();
//				TableauVilles tab2 = new TableauVilles();
//				tab2.setTableauVillesDepFichier(fichier);
//				AlgoInsert algoInsert = new AlgoInsert(tab2);
//				double longueurCircuitInsert = algoInsert.getDistanceTotale();
//
//				TableauVilles tab3 = new TableauVilles();
//				tab3.setTableauVillesDepFichier(fichier);
//				AlgoGenetiqueHybride algoGenetique = new AlgoGenetiqueHybride(tab3);
//				double longueurCircuitGenetique = algoGenetique.getDistanceTotale();
//
//				double meilleureLongueur;
//				Villes meilleurCircuit;
//
//				if ((longueurCircuitGlouton > longueurCircuitInsert)
//						&& (longueurCircuitGenetique > longueurCircuitInsert)) {
//					meilleureLongueur = longueurCircuitInsert;
//					meilleurCircuit = algoInsert.getCircuit();
//				} else if ((longueurCircuitGlouton < longueurCircuitInsert)
//						&& (longueurCircuitGenetique > longueurCircuitGlouton)) {
//					meilleureLongueur = longueurCircuitGlouton;
//					meilleurCircuit = algoGlouton.getCircuit();
//				} else {
//					meilleureLongueur = longueurCircuitGenetique;
//					meilleurCircuit = algoGenetique.getCircuit();
//				}
//
//				writer.printf("Circuit par ID des villes à visiter avec une distance de %.2f et %d villes%n",
//						meilleureLongueur, meilleurCircuit.size() - 1);
//				meilleurCircuit.getVilles().forEach(writer::println);
//
//				compteur++;
//			} catch (IOException e) {
//				e.printStackTrace();
//			}
//		}

	}

}
