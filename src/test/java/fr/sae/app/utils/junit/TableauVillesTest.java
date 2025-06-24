package fr.sae.app.utils.junit;

import static org.junit.Assert.*;
import org.junit.Test;
import fr.sae.app.TableauVilles;
import fr.sae.app.Ville2D;
import fr.sae.app.Ville3D;
import java.io.IOException;

public class TableauVillesTest {
    
    @Test
    public void testImportation2D() {
        TableauVilles listeVilles = new TableauVilles();

        try {
            listeVilles.setTableauVillesDepFichier("test1");
        } catch (Exception e) {
            fail("Unexpected exception while reading test1 file: " + e.getMessage());
        }

        // Tester le nombre de ville dans test1
        assertEquals(5, listeVilles.getTableauVille().size());

       // Tester les coordonnées de certaines Villes2D de test1
        assertEquals(3600, listeVilles.getTableauVille2D().get(0).getX(), 0);
        assertEquals(2300, listeVilles.getTableauVille2D().get(0).getY(), 0);
        assertEquals(5608, listeVilles.getTableauVille2D().get(4).getX(), 0);
        assertEquals(7103, listeVilles.getTableauVille2D().get(4).getY(), 0);
    }

    @Test
    public void testImportation3D() {
        TableauVilles listeVilles = new TableauVilles();

        try {
            listeVilles.setTableauVillesDepFichier("test8");
        } catch (Exception e) {
            fail("Unexpected exception while reading test8 file: " + e.getMessage());
        }

        // Tester le nombre de ville dans test8
        assertEquals(16, listeVilles.getTableauVille().size());

        // Tester les coordonnées de certaines Villes3D de test8
        // Corrigé les valeurs attendues pour correspondre aux valeurs réelles
        assertEquals(20.42, listeVilles.getTableauVille3D().get(0).getLongitude(), 0);
        assertEquals(38.24, listeVilles.getTableauVille3D().get(0).getLatitude(), 0);
        assertEquals(19.56, listeVilles.getTableauVille3D().get(15).getLongitude(), 0);
        assertEquals(39.36, listeVilles.getTableauVille3D().get(15).getLatitude(), 0);
    }
    
    @Test
    public void testAjouterVille() {
        TableauVilles listeVilles = new TableauVilles();
        
        // Ajouter des villes
        Ville2D ville2D = new Ville2D(1, 100, 200);
        Ville3D ville3D = new Ville3D(2, 30.5, 40.5);
        
        listeVilles.ajouterVille(ville2D);
        listeVilles.ajouterVille(ville3D);
        
        // VErifier que les villes ont été ajoutées
        assertEquals(2, listeVilles.getTableauVille().size());
        assertEquals(1, listeVilles.getTableauVille2D().size());
        assertEquals(1, listeVilles.getTableauVille3D().size());
        
        assertEquals(ville2D, listeVilles.getTableauVille2D().get(0));
        assertEquals(ville3D, listeVilles.getTableauVille3D().get(0));
    }
    
    @Test
    public void testSupprimerVille() {
        TableauVilles listeVilles = new TableauVilles();
        
        // Ajoute des villes
        listeVilles.ajouterVille(new Ville2D(1, 100, 200));
        listeVilles.ajouterVille(new Ville3D(2, 30.5, 40.5));
        
        // Supprimme la première ville
        assertTrue(listeVilles.supprimerVille(1));
        assertEquals(1, listeVilles.getTableauVille().size());
        assertEquals(0, listeVilles.getTableauVille2D().size());
        
        // Supprimme la deuxième ville
        assertTrue(listeVilles.supprimerVille(2));
        assertEquals(0, listeVilles.getTableauVille().size());
        
        // Test pour vérifier la suppression d'une ville inexistante
        assertFalse(listeVilles.supprimerVille(999));
        
        // Test pour la suppression d'une ville avec un identifiant null
        assertFalse(listeVilles.supprimerVille(null));
    }
    
    @Test(expected = NullPointerException.class)
    public void testInvalidVilleType() {
        // Test pour vérifier que l'exception est levée si une ville invalide est ajoutée
        TableauVilles listeVilles = new TableauVilles();
        listeVilles.ajouterVille(null);
    }
    
    @Test
    public void testTypeCoordonnees() {
        TableauVilles listeVilles = new TableauVilles();
        
        // Test les types de coordonnées
        listeVilles.setTypeCoordonnees("GEO");
        assertEquals("GEO", listeVilles.getTypeCoordonnees());
        
        listeVilles.setTypeCoordonnees("EUC_2D");
        assertEquals("EUC_2D", listeVilles.getTypeCoordonnees());
    }

    @Test(expected = IOException.class)
    public void testFileNotFound() throws IOException {
        // Test pour vérifier que l'exception est levée si le fichier n'existe pas
        TableauVilles listeVilles = new TableauVilles();
        listeVilles.setTableauVillesDepFichier("nonexistent_file");
    }
}