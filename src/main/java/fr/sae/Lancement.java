package fr.sae;

import java.util.logging.Logger;

import javax.swing.SwingUtilities;

import fr.sae.gui.PageAccueil;

public class Lancement {

	private static final Logger LOGGER = Logger.getLogger(Lancement.class.getName());

	public static void main(String[] args) {
		SwingUtilities.invokeLater(PageAccueil::new);

//		File dossier = new File("src/test/ressources/tmp");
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
//				AlgoGloutonUniversel algo = new AlgoGloutonUniversel(tab);
//				double longueurCircuit = algo.getDistanceTotale();
//				AlgoInsert algoBis = new AlgoInsert(tab);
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
//			File fichierTxt = new File("resultatsCircuit/voyage" + compteur + ".txt");
//			try (PrintWriter writer = new PrintWriter(new FileWriter(fichierTxt))) {
//				TableauVilles tab = new TableauVilles();
//				tab.setTableauVillesDepFichier(fichier);
//				AlgoGloutonUniversel algoGlouton = new AlgoGloutonUniversel(tab);
//				double longueurCircuitGlouton = algoGlouton.getDistanceTotale();
//				AlgoInsert algoInsert = new AlgoInsert(tab);
//				double longueurCircuitInsert = algoInsert.getDistanceTotale();
//				AlgoGenetiqueHybride algoGenetique = new AlgoGenetiqueHybride(tab);
//				double longueurCircuitGenetique = algoGenetique.getDistanceTotale();
//				double meilleureLongueur = Double.NaN;
//				Villes meilleurCircuit;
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
//				if (fichier.isFile()) {
//					writer.printf("Circuit par ID des villes à visiter avec une distance de %.2f et %d villes%n",
//							meilleureLongueur, meilleurCircuit.size()-1);
//					meilleurCircuit.getVilles().forEach(writer::println);
//					compteur++;
//				}
//			} catch (IOException e) {
//				e.printStackTrace();
//			}
//		}

	}

}
