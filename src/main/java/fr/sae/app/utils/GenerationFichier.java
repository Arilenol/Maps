package fr.sae.app.utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Locale;

import fr.sae.app.TableauVilles;

/**
 * Classe utilitaire pour la gestion de fichiers texte et CSV
 */
public class GenerationFichier {
    
    /**
     * Crée un fichier texte vide
     * @param chemin Chemin où créer le fichier (exemple: "dossier/monfichier.txt")
     * @return true si la création a réussi, false sinon
     */
    public static boolean creerFichierTxt(String chemin) {
        try {
            File fichier = new File(chemin);

            if (fichier.getParentFile() != null) {
                fichier.getParentFile().mkdirs();
            }
            return fichier.createNewFile();
        } catch (IOException e) {
            System.err.println("Erreur lors de la création du fichier: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Ajoute du texte à la fin d'un fichier
     * @param chemin Chemin du fichier
     * @param contenu Texte à ajouter
     * @return true si l'ajout a réussi, false sinon
     */
    public static boolean ajouterAuFichier(String chemin, String contenu) {
        try {
            FileWriter writer = new FileWriter(chemin, true);
            writer.write(contenu);
            writer.close();
            return true;
        } catch (IOException e) {
            System.err.println("Erreur lors de l'ajout au fichier: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Crée un fichier CSV contenant son propre chemin absolu.
     *
     * <p>Le fichier est créé (ou remplacé) au chemin spécifié.
     * Le dossier parent est créé s’il n’existe pas.</p>
     *
     * @param cheminFichier chemin du fichier CSV à créer (devrait se terminer par ".csv")
     * @throws IOException en cas d’erreur d’E/S
     */
    public static void creerFichierCSV(String cheminFichier) throws IOException {
        Path fichier = Paths.get(cheminFichier).toAbsolutePath();

        // Créer le répertoire parent s'il n'existe pas
        Path parent = fichier.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }

        // Écrire dans le fichier une seule ligne avec son propre chemin absolu
        String contenu = fichier.toString() + System.lineSeparator();
        Files.writeString(fichier, contenu,
                          StandardOpenOption.CREATE,
                          StandardOpenOption.TRUNCATE_EXISTING);
    }

    
    /**
     * Ajoute une ligne à un fichier CSV
     * @param chemin Chemin du fichier CSV
     * @param ligne Données de la ligne à ajouter
     * @return true si l'ajout a réussi, false sinon
     */
    public static boolean ajouterLigneCSV(String chemin, String[] ligne) {
        try {
            FileWriter writer = new FileWriter(chemin, true);
            
            for (int i = 0; i < ligne.length; i++) {
                writer.write(ligne[i]);
                if (i < ligne.length - 1) {
                    writer.write(";"); // Séparateur par défaut
                }
            }
            writer.write("\n");
            
            writer.close();
            return true;
        } catch (IOException e) {
            System.err.println("Erreur lors de l'ajout de ligne au CSV: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Lit le contenu d'un fichier texte
     * @param chemin Chemin du fichier
     * @return Le contenu du fichier ou null en cas d'erreur
     */
    public static String lireFichier(String chemin) {
        try {
            // Ouvre le fichier en lecture
            FileReader fileReader = new FileReader(chemin);
            BufferedReader reader = new BufferedReader(fileReader);
            
            // Lit le contenu ligne par ligne
            StringBuilder contenu = new StringBuilder();
            String ligne;
            while ((ligne = reader.readLine()) != null) {
                contenu.append(ligne).append("\n");
            }
            
            reader.close();
            return contenu.toString();
        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture du fichier: " + e.getMessage());
            return null;
        }
    }
    
    
	/**
	 * Enregistre un fichier texte ou CSV avec le contenu fourni.
	 *
	 * @param chemin      chemin absolu ou relatif du fichier (avec ou sans
	 *                    extension)
	 * @param contenu     contenu à écrire dans le fichier
	 * @param typeFichier "txt" ou "csv" (indifférent à la casse)
	 * @throws IOException              si une erreur d’E/S survient
	 * @throws IllegalArgumentException si le type de fichier est différent de "txt"
	 *                                  ou "csv"
	 */
	public static void enregistrerFichier(String chemin, TableauVilles contenu, String typeFichier) throws IOException {
		// Validation et normalisation de l’extension
		String ext = typeFichier.toLowerCase(Locale.ROOT);
		if (!ext.equals("txt") && !ext.equals("csv")) {
			throw new IllegalArgumentException(
					"typeFichier doit être \"txt\" ou \"csv\" (valeur reçue : " + typeFichier + ')');
		}
		if (!chemin.toLowerCase(Locale.ROOT).endsWith("." + ext)) {
			// ajoute l’extension manquante
			chemin += "." + ext;
		}
		
		StringBuilder ligne = new StringBuilder();
		ligne.append("NAME: idk"+contenu.getTableauVille().size()+"\r\n"
				+ "TYPE: TSP\r\n"
				+ "COMMENT: "+ contenu.getTableauVille().size() +" locations\r\n"
				+ "DIMENSION: 52\r\n"
				+ "EDGE_WEIGHT_TYPE: "+ contenu.getTypeCoordonnees() +"\r\n"
				+ "NODE_COORD_SECTION\n");
		// Préparation du chemin et création des dossiers parents
		Path fichier = Paths.get(chemin).toAbsolutePath();
		Files.createDirectories(fichier.getParent());
		
		Files.writeString(fichier, ligne.toString(), StandardCharsets.UTF_8, StandardOpenOption.CREATE,
				StandardOpenOption.TRUNCATE_EXISTING);

		if ("GEO".equals(contenu.getTypeCoordonnees())) {			
			ligne.append(copieFichierGeo(contenu, ligne, ext));
		} else if ("EUC".equals(contenu.getTypeCoordonnees())) {
			ligne.append(copieFichierEuc(contenu, ligne, ext));
		}
		// Écriture (création ou remplacement du fichier existant)
		Files.writeString(fichier, ligne.toString(), StandardCharsets.UTF_8, StandardOpenOption.CREATE,
				StandardOpenOption.TRUNCATE_EXISTING);
	}
	
	private static StringBuilder copieFichierEuc(TableauVilles contenu, StringBuilder ligne, String ext) {
		for (int i = 0; i < contenu.getTableauVille2D().size(); i++) {
			ligne.append(contenu.getTableauVille2D().get(i).getId() + " "
					+ contenu.getTableauVille2D().get(i).getX() + " "
					+ contenu.getTableauVille2D().get(i).getY() + '\n');
		}
		// Pour les CSV, on garantit une fin de ligne
		if (ext.equals("csv") && !ligne.toString().endsWith(System.lineSeparator())) {
			ligne.append(System.lineSeparator());
		}
		return ligne;
	}
	
	private static StringBuilder copieFichierGeo(TableauVilles contenu, StringBuilder ligne, String ext) {
		for (int i = 0; i < contenu.getTableauVille3D().size(); i++) {
			ligne.append(contenu.getTableauVille3D().get(i).getId() + " "
					+ contenu.getTableauVille3D().get(i).getLatitude() + " "
					+ contenu.getTableauVille3D().get(i).getLongitude() + '\n');
		}
		// Pour les CSV, on garantit une fin de ligne
		if (ext.equals("csv") && !ligne.toString().endsWith(System.lineSeparator())) {
			ligne.append(System.lineSeparator());
		}
		return ligne;
	}
    
    
    
}