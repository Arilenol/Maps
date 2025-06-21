package fr.sae.app;

import java.io.*;
import java.util.*;

public class FichiersRecents {
	private final List<File> fichiers = new LinkedList<>();
	private final File fichierSauvegarde = getFichierRecents();

	public FichiersRecents() {
		chargerDepuisFichier();
	}

	public void ajouterFichier(File fichier) {
		fichiers.remove(fichier); // éviter les doublons
		fichiers.add(0, fichier); // ajout en tête
		if (fichiers.size() > 4) {
			fichiers.remove(fichiers.size() - 1); // max 4 fichiers
		}
	}
	
	public File getFichierSauvegarde() {
		return fichierSauvegarde;
	}

	// Renvoie une copie de la liste actuelle
	public List<File> getFichiers() {
		return List.copyOf(fichiers);
	}

	// Sauvegarde la liste dans le fichier caché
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

	// Renvoie le fichier caché selon le système d'exploitation
	private static File getFichierRecents() {
		String userHome = System.getProperty("user.home");
		String os = System.getProperty("os.name").toLowerCase();

		File dossier;
		if (os.contains("win")) {
			String appData = System.getenv("APPDATA");
			dossier = new File(appData, "MonApp"); // ex: C:\Users\Nom\AppData\Roaming\MonApp
		} else {
			dossier = new File(userHome, ".monapp"); // ex: ~/.monapp
		}

		if (!dossier.exists()) {
			dossier.mkdirs();
		}

		return new File(dossier, "recents.txt");
	}
}
