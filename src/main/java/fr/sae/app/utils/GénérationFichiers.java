package main.java.fr.sae.app.utils;

import java.io.*;

/**
 * Classe utilitaire pour la gestion de fichiers texte et CSV
 */
public class GénérationFichiers {
    
    /**
     * Crée un fichier texte vide
     * @param chemin Chemin où créer le fichier (exemple: "dossier/monfichier.txt")
     * @return true si la création a réussi, false sinon
     */
    public static boolean créerFichier(String chemin) {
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
     * Écrit du texte dans un fichier (remplace le contenu existant)
     * @param chemin Chemin du fichier
     * @param contenu Texte à écrire
     * @return true si l'écriture a réussi, false sinon
     */
    public static boolean écrireFichier(String chemin, String contenu) {
        try {
            FileWriter writer = new FileWriter(chemin, false);
            writer.write(contenu);
            writer.close();
            return true;
        } catch (IOException e) {
            System.err.println("Erreur lors de l'écriture dans le fichier: " + e.getMessage());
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
     * Crée un fichier CSV avec des données
     * @param chemin Chemin du fichier (exemple: "dossier/monfichier.csv")
     * @param entetes Liste des entêtes de colonnes
     * @param lignes Liste des lignes de données
     * @return true si la création a réussi, false sinon
     */
    public static boolean créerFichierCSV(String chemin, String[] entetes, String[][] lignes) {
        try {
            // Crée le fichier
            File fichier = new File(chemin);
            if (fichier.getParentFile() != null) {
                fichier.getParentFile().mkdirs();
            }
            fichier.createNewFile();

            FileWriter writer = new FileWriter(chemin);
            if (entetes != null && entetes.length > 0) {
                for (int i = 0; i < entetes.length; i++) {
                    writer.write(entetes[i]);
                    if (i < entetes.length - 1) {
                        writer.write(";"); // Séparateur par défaut
                    }
                }
                writer.write("\n");
            }

            if (lignes != null) {
                for (String[] ligne : lignes) {
                    for (int i = 0; i < ligne.length; i++) {
                        writer.write(ligne[i]);
                        if (i < ligne.length - 1) {
                            writer.write(";"); // Séparateur par défaut
                        }
                    }
                    writer.write("\n");
                }
            }
            
            writer.close();
            return true;
        } catch (IOException e) {
            System.err.println("Erreur lors de la création du fichier CSV: " + e.getMessage());
            return false;
        }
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
}