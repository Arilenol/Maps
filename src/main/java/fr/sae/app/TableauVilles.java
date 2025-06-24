package fr.sae.app;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TableauVilles {

	private List<Ville> villes;
	private String typeCoordonnees;

	public TableauVilles() {
		this.villes = new ArrayList<>();
	}

	/**
	 * Retourne la liste des villes..
	 *
	 * @return Une liste d'objets
	 */

	public List<Ville> getTableauVille() {
		return villes;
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

	/**
	 * Ajoute une ville à la collection interne tableauVilles si, et seulement si,
	 * l’instance fournie est de type Ville2D ou Ville3D.
	 * <p>
	 * La méthode effectue un contrôle au moment de l’appel ; toute instance d’un
	 * autre sous‑type de {@link Ville} (ou une référence {@code null}) est rejetée
	 * via une {@link IllegalArgumentException}.
	 * </p>
	 *
	 * @param ville la ville à ajouter ; doit être une instance valide de
	 *              {@link Ville2D} ou {@link Ville3D}.
	 *
	 * @throws IllegalArgumentException si {@code ville} est {@code null} ou
	 *                                  n’appartient pas aux sous classes acceptées.
	 */
	public void ajouterVille(Ville ville) throws IllegalArgumentException {
		switch (ville) {
		case Ville2D v1 -> this.villes.add(v1);

		case Ville3D v1 -> this.villes.add(v1);

		default -> throw new IllegalArgumentException();
		}
	}

	/**
	 * Supprime la première ville correspondant à l’identifiant donné de la liste
	 * tableauVilles.
	 * <p>
	 * Si aucune ville ne correspond à l’ID spécifié, la liste reste inchangée.
	 * </p>
	 *
	 * @param id l’identifiant unique de la ville à supprimer ; ne doit pas être
	 *           {@code null}.
	 * @return {@code true} si une ville a été trouvée et supprimée, {@code false}
	 *         sinon (aucune correspondance ou {@code id} nul).
	 */
	public boolean supprimerVille(Integer id) {
		if (id == null)
			return false;

		return villes.removeIf(ville -> id.equals(ville.getId()));
	}

	/**
	 * 
	 *
	 * @return Une liste d'objets
	 */
	private <T> List<T> getTableauVille(Class<T> classType) {
		List<T> listVilles = new ArrayList<>();
		villes.forEach(v -> {
			if (classType.isInstance(v)) {
				listVilles.add(classType.cast(v));
			}
		});
		return listVilles;
	}

	/**
	 * Prend un String en paramètre et essaye de l'ouvrir pour charger les
	 * coordonnées que contient le fichier dans une ArrayList
	 * 
	 * @param fichier chaine qui est le nom de votre fichier
	 * @throws IOException
	 */
	public void setTableauVillesDepFichier(String fichier) throws IOException {
		if (!fichier.endsWith(".txt")) {
			fichier = fichier + ".txt"; // enlève ".txt"
		}

		// Chemin vers le fichier dans le dossier src/files
		Path path = Paths.get("src/test/ressources").resolve(fichier);
		setTableauVillesDepFichier(path.toFile());
	}


	private static final String EUC_2_2D_TYPE = "EUC_2D";
	private static final String GEO_TYPE = "GEO";
	private static final String GROUP_COORD = "GroupCoord";
	private static final String EDGE_WEIGHT_TYPE_COORD = "^(?i)EDGE_WEIGHT_TYPE\\s{0,2}:\\s{0,2}(?<" + GROUP_COORD + ">.{3,6})$";
	private static final Pattern EDGE_WEIGHT_TYPE_LINE_PATTERN = Pattern.compile(EDGE_WEIGHT_TYPE_COORD);

	// Coordonnées : ID X Y (avec ou sans espaces en trop, valeurs négatives ou non)
	private static final Pattern COORD = Pattern.compile("^\\s*(\\d+)\\s+(\\-?\\d+(\\.\\d+)?)\\s+(\\-?\\d+(\\.\\d+)?)$");

	public void setTableauVillesDepFichier(File file) throws IOException {
	    try (FileInputStream fis = new FileInputStream(file); Scanner scanner = new Scanner(fis)) {
	        String line;
	        while (scanner.hasNextLine() && !(line = scanner.nextLine().trim()).equals("EOF")) {

	            // Vérifie et stocke le type de coordonnées si trouvé
	            if (isExpectedGeoOrEuc2DType(line)) {
	                continue;
	            }

	            Matcher matcher = COORD.matcher(line);
	            if (matcher.matches()) {
	                int id = Integer.parseInt(matcher.group(1));
	                double x = Double.parseDouble(matcher.group(2));
	                double y = Double.parseDouble(matcher.group(4));

	                switch (this.typeCoordonnees) {
	                    case GEO_TYPE -> this.villes.add(new Ville3D(id, x, y));
	                    case EUC_2_2D_TYPE -> this.villes.add(new Ville2D(id, x, y));
	                    default -> throw new IllegalArgumentException("Unexpected value: " + this.typeCoordonnees);
	                }
	            }
	        }
	    }
	}


	private void creerVille3DType(Integer identifier, String[] mots) {
		Ville3D v1 = new Ville3D(identifier, Double.parseDouble(mots[1]), Double.parseDouble(mots[2]));
		this.villes.add(v1);
	}

	private void creerVille2DType(Integer identifier, String[] mots) {
		Ville2D v1 = new Ville2D(identifier, Double.parseDouble(mots[1]), Double.parseDouble(mots[2]));
		this.villes.add(v1);
	}

	/**
	 * @param line
	 * @return
	 */
	private boolean isExpectedGeoOrEuc2DType(String line) {
		boolean expectedType = false;
		Matcher matcherEdgeWeight = EDGE_WEIGHT_TYPE_LINE_PATTERN.matcher(line);
		if (matcherEdgeWeight.find()) {
			String groupCoord = matcherEdgeWeight.group(GROUP_COORD);
			if (EUC_2_2D_TYPE.equals(groupCoord) || GEO_TYPE.equals(groupCoord)) {
				expectedType = true;
				this.typeCoordonnees = groupCoord;
			}
		}
		return expectedType;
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
