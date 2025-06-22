package fr.sae.app.utils.junit;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

import org.junit.Test;

import fr.sae.app.FichiersRecents;

public class TestFichiersRecents {

	@Test
	public void testAjouterFichier() {
		FichiersRecents mf = new FichiersRecents();

		// Création de mes fichiers tests
		File monFichier = new File("Test");
		File monFichierBis = new File("Test2");

		// Tests de la fonction ajouterFichier
		mf.ajouterFichier(monFichier);
		mf.ajouterFichier(monFichierBis);

		// Liste chaînée donc mon 2ème fichier ajouté est le premier
		assertEquals("Test2", mf.getFichiers().get(0).getName());
		assertEquals("Test", mf.getFichiers().get(1).getName());
	}

	@Test
	public void testSauvegarderDansFichier() {
		FichiersRecents mf = new FichiersRecents();

		// Création de mes fichiers tests
		File monFichier = new File("Test");
		File monFichierBis = new File("Test2");

		// Tests de la fonction SauvegarderDansFichier
		mf.ajouterFichier(monFichier);
		mf.ajouterFichier(monFichierBis);
		mf.sauvegarderDansFichier();

		// Réouverture et lecture du fichier
		FichiersRecents myFiles = new FichiersRecents();

		String line;
		int nb;
		try (FileInputStream file = new FileInputStream(myFiles.getFichierSauvegarde());
				Scanner scanner = new Scanner(file)) {
			line = null;
			nb = 0;
			while (scanner.hasNextLine()) {
				line = scanner.nextLine();
				nb++;
				switch (nb) {
				case 1 -> assertTrue(line.endsWith("Test2"));
				case 2 -> assertTrue(line.endsWith("Test"));
				default -> {
					// Ne rien faire car seulement les 2 premiers nous intéressent
				}
				}
			}

		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
