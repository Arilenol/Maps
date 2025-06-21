package fr.sae.app.utils.junit;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.Before;
import org.junit.Test;

import fr.sae.app.TableauVilles;
import fr.sae.app.Ville;
import fr.sae.app.Ville2D;
import fr.sae.app.Ville3D;
import fr.sae.app.utils.AlgoRandomCircuit;

public class AlgoRandomCircuitTest {

    private TableauVilles tableauVilles;
    
    /**
     * Prépare un jeu de données commun (tableau de villes) 
     * qui sera utilisé par tous les tests.
     * ça permet d'eviter de redéfinir le jeu de données
     */
    @Before
    public void setUp() {
        tableauVilles = new TableauVilles();
        
        tableauVilles.getTableauVille().add(new Ville2D(1, 0, 0));
        tableauVilles.getTableauVille().add(new Ville2D(2, 3, 0));
        tableauVilles.getTableauVille().add(new Ville2D(3, 0, 4));
        tableauVilles.getTableauVille().add(new Ville2D(4, 3, 4));
    }

    /**
     * Teste que le constructeur initialise correctement l'objet AlgoRandomCircuit.
     * Vérifie que le circuit est créé, contient toutes les villes
     * et que la distance totale est calculée.
     */
    @Test
    public void testConstructeur() {
        AlgoRandomCircuit algo = new AlgoRandomCircuit(tableauVilles);
        
        assertNotNull(algo.getCircuit());
        assertEquals(4, algo.getCircuit().size());
        assertTrue(algo.getDistanceTotale() > 0);
    }
    
    @Test
    public void testGenererCircuitHamiltonienAleatoire() {
        AlgoRandomCircuit algo = new AlgoRandomCircuit(tableauVilles);
        
        List<Ville> circuitInitial = new ArrayList<>(algo.getCircuit());
        double distanceInitiale = algo.getDistanceTotale();
        
        algo.genererCircuitHamiltonienAleatoire();
        
        assertEquals(4, algo.getCircuit().size());
        
        Set<Integer> ids = new HashSet<>();
        for (Ville ville : algo.getCircuit()) {
            ids.add(ville.getId());
        }
        assertEquals(4, ids.size());
    }
    
    @Test
    public void testGetCircuit() {
        AlgoRandomCircuit algo = new AlgoRandomCircuit(tableauVilles);
        
        List<Ville> circuit = algo.getCircuit();
        assertNotNull(circuit);
        assertEquals(4, circuit.size());
        
        Set<Integer> idsCircuit = new HashSet<>();
        for (Ville ville : circuit) {
            idsCircuit.add(ville.getId());
        }
        
        Set<Integer> idsTableau = new HashSet<>();
        for (Ville ville : tableauVilles.getTableauVille()) {
            idsTableau.add(ville.getId());
        }
        
        assertEquals(idsTableau, idsCircuit);
    }
    
    @Test
    public void testGetDistanceTotale() {
        AlgoRandomCircuit algo = new AlgoRandomCircuit(tableauVilles);
        
        double distance = algo.getDistanceTotale();
        assertTrue(distance > 0);
    }
    
    @Test
    public void testCircuitVide() {
        TableauVilles tableauVide = new TableauVilles();
        AlgoRandomCircuit algo = new AlgoRandomCircuit(tableauVide);
        
        assertTrue(algo.getCircuit().isEmpty());
        assertEquals(0.0, algo.getDistanceTotale(), 0.001);
    }
    
    @Test
    public void testVilles3D() {
        TableauVilles tableauVilles3D = new TableauVilles();
        tableauVilles3D.getTableauVille().add(new Ville3D(1, 10, 20));
        tableauVilles3D.getTableauVille().add(new Ville3D(2, 30, 40));
        
        AlgoRandomCircuit algo = new AlgoRandomCircuit(tableauVilles3D);
        
        assertEquals(2, algo.getCircuit().size());
        assertTrue(algo.getDistanceTotale() > 0);
    }
}