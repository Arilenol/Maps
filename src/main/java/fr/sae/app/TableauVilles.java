package fr.sae.app;

import java.io.File;
import java.io.FileInputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TableauVilles {

	private List<Ville> tableauVilles;
	private String typeCoordonnees;
	private int nbId = 0 ;

	public TableauVilles() {
		this.tableauVilles = new ArrayList<>();
	}

	/**
	 * Retourne la liste des villes..
	 *
	 * @return Une liste d'objets
	 */

	public List<Ville> getTableauVille() {
		return tableauVilles;
	}

	/**
	 * Retourne la liste des villes en 2D.
	 *
	 * @return Une liste d'objets
	 */
	public List<Ville2D> getTableauVille2D() {
		/**
		 * List<Ville2D> villes2D = new ArrayList<>(); tableauville.forEach(v -> { if (v
		 * instanceof Ville2D ville2D) { villes2D.add(ville2D); } }); return villes2D;
		 */
		return getTableauVille(Ville2D.class);
	}

	/**
	 * Retourne la liste des villes en 2D.
	 *
	 * @return Une liste d'objets
	 */
	public List<Ville3D> getTableauVille3D() {
		return getTableauVille(Ville3D.class);
	}

	public void ajouterVilles(Ville ville) throws IllegalArgumentException {
		
		if (ville instanceof Ville2D v1) {
			this.tableauVilles.add(v1);
		} else if (ville instanceof Ville3D v1) {
			this.tableauVilles.add(v1);
		} else {
			throw new IllegalArgumentException();
		}
	}
	
	/**
	 * 
	 *
	 * @return Une liste d'objets
	 */
	private <T> List<T> getTableauVille(Class<T> classType) {
		List<T> villes = new ArrayList<>();
		tableauVilles.forEach(v -> {
			if (classType.isInstance(v)) {
				villes.add(classType.cast(v));
			}
		});
		return villes;
	}

	/**
	 * Prend un String en paramètre et essaye de l'ouvrir pour charger les
	 * coordonnées que contient le fichier dans une ArrayList
	 * 
	 * @param une chaine qui est le nom de votre fichier
	 * @throws Exception
	 */
	public void setTableauVillesDepFichier(String fichier) throws Exception {
		boolean trouve = true;
		String extrait = fichier;
		int i;
		for (i = 0; i < fichier.length() - 3 && trouve; i++) {
			if (fichier.charAt(i) == '.') {
				extrait = fichier.substring(i, i + 4);
				if (extrait.equals(".txt")) {
					trouve = false;
				}
			}
		}

		if (trouve == false) {
			extrait = fichier.substring(0, i - 1);
		}
		// Chemin vers le fichier dans le dossier src/files
		Path path = Paths.get("src/test/ressources").resolve(extrait + ".txt");
		setTableauVillesDepFichier(path.toFile());
	}

	public void setTableauVillesDepFichier(File file) throws Exception {
		try {

			// Ouvrir le fichier
			// Try avec ressources permet de fermer le fichier automatiquement lorsqu'on
			// quitte le try meme sur exception
			try (FileInputStream fis = new FileInputStream(file); Scanner scanner = new Scanner(fis)) {
				String line = null;
				int nbligne = 0;
				// Lire le fichier ligne par ligne
				while (scanner.hasNextLine() && !(line = scanner.nextLine().trim()).equals("EOF")) {
					nbligne++;
					String[] mot = line.split(" ");
					if (nbligne == 5) {
						this.typeCoordonnees = mot[1];
					}
					if (mot.length == 3) {
						Integer identifier = readIdentifier(mot);
						if (identifier != null) {
							if (this.typeCoordonnees.equals("GEO")) {
								Ville3D v1 = new Ville3D(identifier, Double.parseDouble(mot[1]),
										Double.parseDouble(mot[2]));
								this.tableauVilles.add(v1);
							} else {
								Ville2D v1 = new Ville2D(identifier, Double.parseDouble(mot[1]),
										Double.parseDouble(mot[2]));
								this.tableauVilles.add(v1);
							}
						}
					}
				}
			}
		} catch (Exception e) {
			throw e;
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

	public String getTypeCoordonnees() {
		return typeCoordonnees;
	}

	public void setTypeCoordonnees(String typeCoordonnees) {
		this.typeCoordonnees = typeCoordonnees;
	}
}
