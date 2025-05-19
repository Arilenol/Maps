package app;

import Error.Too_many_fields;
import java.io.FileInputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class TableauVilles {

	private ArrayList<Ville2D> tableauville;

	public TableauVilles() {
		this.tableauville = new ArrayList<Ville2D>();
	}

	/**
	 * Retourne la liste des villes en 2D.
	 *
	 * @return Une liste d'objets 
	 */

	public ArrayList<Ville2D> getTableauville() {
		return tableauville;
	}

	/**
	 * Prend un String en paramètre et essaye de l'ouvrir pour charger les
	 * coordonnées que contient le fichier dans une ArrayList
	 * 
	 * @param une chaine qui est le nom de votre fichier
	 */
	public void setTableauvilledepFichier(String fichier) {
		try {
			// Chemin vers le fichier dans le dossier src/files
			Path path = Paths.get("src/files").resolve(fichier + ".txt");

			// Ouvrir le fichier
			// Try avec ressources permet de fermer le fichier automatiquement lorsqu'on
			// quitte le try meme sur exception
			try (FileInputStream file = new FileInputStream(path.toFile()); Scanner scanner = new Scanner(file)) {
				String line = null;
				// Lire le fichier ligne par ligne
				while (scanner.hasNextLine() && !(line = scanner.nextLine().trim()).equals("EOF")) {

					String[] mot = line.split(" ");
					if (mot.length == 3) {
						Integer identifier = readIdentifier(mot);
						if (identifier != null) {
							Ville2D v1 = new Ville2D(identifier, Double.parseDouble(mot[1]),
									Double.parseDouble(mot[2]));
							this.tableauville.add(v1);
						}
					}
				}
			}
			/**
			 * FileInputStream file = new FileInputStream(path.toFile()); Scanner scanner =
			 * new Scanner(file);
			 * 
			 * String line = null; // Lire le fichier ligne par ligne while
			 * (scanner.hasNextLine() && !(line = scanner.nextLine().trim()).equals("EOF"))
			 * {
			 * 
			 * String[] mot = line.split(" "); if (!line.equals("EOF") &&
			 * line.charAt(0)>='1' && line.charAt(0)<='9') { mot = line.split(" "); if
			 * (mot.length>=4) { throw new Too_many_fields(); }
			 * System.out.println(mot.length); Ville2D v1 = new Ville2D(identifier,
			 * Double.parseDouble(mot[1]), Double.parseDouble(mot[2]));
			 * this.tableauville.add(v1);
			 * 
			 * } }
			 * 
			 * scanner.close(); // fermeture du scanner
			 */
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Tente de convertir le premier élément d'un tableau de chaînes en entier.
	 * <p>
	 * Si la conversion échoue (par exemple si ce n'est pas un nombre), la méthode
	 * retourne {@code null}.
	 *
	 * @param mot Tableau de chaînes de caractères (le premier élément sera analysé)
	 * @return Un entier si la conversion réussit, sinon {@code null}
	 */
	private Integer readIdentifier(String[] mot) {
		Integer value;
		try {
			value = Integer.parseInt(mot[0]);
		} catch (NumberFormatException e) {
			value = null;
		}
		return value;
	}

}
