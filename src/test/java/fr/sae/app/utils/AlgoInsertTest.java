package fr.sae.app.utils;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.Before;
import org.junit.Test;

import fr.sae.app.TableauVilles;
import fr.sae.app.Ville;
import fr.sae.app.Ville2D;
import fr.sae.app.Ville3D;
import fr.sae.app.utils.AlgoInsert;

public class AlgoInsertTest {

    private TableauVilles tableauVilles;
    
    @Before
    public void setUp() {
        tableauVilles = new TableauVilles();
        
        tableauVilles.getTableauVille().add(new Ville2D(1, 0, 0));
        tableauVilles.getTableauVille().add(new Ville2D(2, 3, 0));
        tableauVilles.getTableauVille().add(new Ville2D(3, 0, 4));
        tableauVilles.getTableauVille().add(new Ville2D(4, 3, 4));
    }

    @Test
    public void testConstructeur() {
        AlgoInsert algo = new AlgoInsert(tableauVilles);
        
        assertNotNull(algo.getCircuit());
        assertEquals(4, algo.getCircuit().size());
        assertTrue(algo.getDistanceTotale() > 0);
    }
    
    @Test
    public void testGenererMeilleurCircuit() {
        AlgoInsert algo = new AlgoInsert(tableauVilles);
        
        List<Ville> circuit = algo.getCircuit().getVilles();
        assertEquals(4, circuit.size());
        
        Set<Integer> ids = new HashSet<>();
        for (Ville ville : circuit) {
            ids.add(ville.getId());
        }
        assertEquals(4, ids.size());
        
        double distance = algo.getDistanceTotale();
        assertTrue("Distance devrait être positive", distance > 0);
        assertTrue("Distance devrait être au moins égale au périmètre du rectangle (14)", distance >= 14.0);
    }
    
    @Test
    public void testGetCircuit() {
        AlgoInsert algo = new AlgoInsert(tableauVilles);
        
        List<Ville> circuit = algo.getCircuit().getVilles();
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
        AlgoInsert algo = new AlgoInsert(tableauVilles);
        
        double distance = algo.getDistanceTotale();
        assertTrue(distance > 0);
    }
    
    @Test
    public void testCircuitVide() {
        TableauVilles tableauVide = new TableauVilles();
        AlgoInsert algo = new AlgoInsert(tableauVide);
        
        assertTrue(algo.getCircuit().isEmpty());
        assertEquals(0.0, algo.getDistanceTotale(), 0.001);
    }
    
    @Test
    public void testVilles3D() {
        TableauVilles tableauVilles3D = new TableauVilles();
        tableauVilles3D.getTableauVille().add(new Ville3D(1, 10, 20));
        tableauVilles3D.getTableauVille().add(new Ville3D(2, 30, 40));
        
        AlgoInsert algo = new AlgoInsert(tableauVilles3D);
        
        assertEquals(2, algo.getCircuit().size());
        assertTrue(algo.getDistanceTotale() > 0);
    }
    
    @Test
    public void testStabilite() {
        AlgoInsert algo1 = new AlgoInsert(tableauVilles);
        AlgoInsert algo2 = new AlgoInsert(tableauVilles);
        
        assertEquals(algo1.getDistanceTotale(), algo2.getDistanceTotale(), 0.001);
        
        List<Ville> circuit1 = algo1.getCircuit().getVilles();
        List<Ville> circuit2 = algo2.getCircuit().getVilles();
        
        assertEquals(circuit1.size(), circuit2.size());
        
        for (int i = 0; i < circuit1.size(); i++) {
            assertEquals(circuit1.get(i).getId(), circuit2.get(i).getId());
        }
    }
    
    @Test
    public void testCircuitHamiltonien() {
        AlgoInsert algo = new AlgoInsert(tableauVilles);
        List<Ville> circuit = algo.getCircuit().getVilles();
        
        Set<Integer> villesVisitees = new HashSet<>();
        for (Ville ville : circuit) {
            assertFalse("Ville " + ville.getId() + " apparaît plus d'une fois", 
                        villesVisitees.contains(ville.getId()));
            villesVisitees.add(ville.getId());
        }
        
        assertEquals(tableauVilles.getTableauVille().size(), villesVisitees.size());
    }
}