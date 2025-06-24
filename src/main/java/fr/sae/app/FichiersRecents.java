package fr.sae.app;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;

/**
 * Gère une liste de fichiers récemment ouverts par l'utilisateur.
 * <p>
 * Cette classe permet d'ajouter, de récupérer et de persister les fichiers
 * récents dans un fichier local, propre à l'utilisateur et indépendant du
 * système d'exploitation. Elle limite automatiquement la liste à 4 fichiers
 * pour éviter un historique trop long.
 * </p>
 */
public class FichiersRecents {
	private final List<File> fichiers = new LinkedList<>();
	private final File fichierSauvegarde = getFichierRecents();

	public FichiersRecents() {
		chargerDepuisFichier();
	}

	/**
	 * Ajoute un fichier à la liste des fichiers récents. Si le fichier est déjà
	 * présent, il est replacé en tête. La liste est limitée à 4 fichiers.
	 *
	 * @param fichier le fichier à ajouter
	 */
	public void ajouterFichier(File fichier) {
		fichiers.remove(fichier); // éviter les doublons
		fichiers.add(0, fichier); // ajout en tête
		if (fichiers.size() > 4) {
			fichiers.remove(fichiers.size() - 1); // max 4 fichiers
		}
	}

	/**
	 * Renvoie le fichier utilisé pour sauvegarder la liste des fichiers récents.
	 *
	 * @return le fichier de sauvegarde local
	 */
	public File getFichierSauvegarde() {
		return fichierSauvegarde;
	}

	/**
	 * Renvoie une copie immuable de la liste actuelle des fichiers récents.
	 *
	 * @return la liste des fichiers récents
	 */
	public List<File> getFichiers() {
		return List.copyOf(fichiers);
	}

	/**
	 * Sauvegarde la liste actuelle des fichiers récents dans un fichier local, un
	 * fichier texte stocké dans un répertoire spécifique à l'application.
	 */
	public void sauvegarderDansFichier() {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(fichierSauvegarde))) {
			for (File f : fichiers) {
				if (f.getAbsoluteFile() != null) {
					writer.write(f.getAbsolutePath());
					writer.newLine();
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	// Lit la liste depuis le fichier caché
	private void chargerDepuisFichier() {
		if (!fichierSauvegarde.exists()) {
			return;
		}
		try (BufferedReader reader = new BufferedReader(new FileReader(fichierSauvegarde))) {
			String line;
			while ((line = reader.readLine()) != null) {
				File f = new File(line);
				if (f.exists()) {
					fichiers.add(f);
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Détermine le fichier de sauvegarde à utiliser selon le système
	 * d'exploitation. Sur Windows, il est stocké dans le dossier
	 * AppData\Roaming\MonApp. Sur Unix/Linux/macOS, il est stocké dans le dossier
	 * ~/.monapp.
	 *
	 * @return le fichier de sauvegarde pour les fichiers récents
	 */
	private static File getFichierRecents() {
		String userHome = System.getProperty("user.home");
		String os = System.getProperty("os.name").toLowerCase();

		File dossier;
		if (os.contains("win")) {
			String appData = System.getenv("APPDATA");
			/// ex: C:\Users\Nom\AppData\Roaming\MonApp
			dossier = new File(appData, "MonApp");
		} else {
			// ex: ~/.monapp
			dossier = new File(userHome, ".monapp");
		}

		if (!dossier.exists()) {
			dossier.mkdirs();
		}

		return new File(dossier, "recents.txt");
	}
}
