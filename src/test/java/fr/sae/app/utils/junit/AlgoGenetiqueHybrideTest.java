package fr.sae.app.utils.junit;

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
import fr.sae.app.Villes;
import fr.sae.app.utils.AlgoGenetiqueHybride;

public class AlgoGenetiqueHybrideTest {

    private TableauVilles tableauVilles2D;
    private TableauVilles tableauVilles3D;
    private TableauVilles tableauPetit;
    
    @Before
    public void setUp() {
        tableauVilles2D = new TableauVilles();
        tableauVilles2D.ajouterVille(new Ville2D(1, 0, 0));
        tableauVilles2D.ajouterVille(new Ville2D(2, 3, 0));
        tableauVilles2D.ajouterVille(new Ville2D(3, 3, 4));
        tableauVilles2D.ajouterVille(new Ville2D(4, 0, 4));
        
        tableauVilles3D = new TableauVilles();
        tableauVilles3D.ajouterVille(new Ville3D(1, 48.8566, 2.3522));
        tableauVilles3D.ajouterVille(new Ville3D(2, 45.7640, 4.8357));
        tableauVilles3D.ajouterVille(new Ville3D(3, 43.2965, 5.3698));
        
        tableauPetit = new TableauVilles();
        tableauPetit.ajouterVille(new Ville2D(1, 0, 0));
        tableauPetit.ajouterVille(new Ville2D(2, 1, 1));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testConstructeurAvecTableauNull() {
        new AlgoGenetiqueHybride(null);
    }

    @Test
    public void testConstructeurAvecTableauVide() {
        TableauVilles tableauVide = new TableauVilles();
        AlgoGenetiqueHybride algo = new AlgoGenetiqueHybride(tableauVide);
        
        assertEquals(0, algo.getNombreVilles());
        assertEquals(0.0, algo.getDistanceTotale(), 0.001);
        assertTrue(algo.getCircuit().getVilles().isEmpty());
    }

    @Test
    public void testConstructeur() {
        AlgoGenetiqueHybride algo = new AlgoGenetiqueHybride(tableauVilles2D);
        
        assertNotNull(algo.getCircuit());
        assertEquals(4, algo.getNombreVilles());
        assertTrue(algo.getDistanceTotale() > 0);
        assertTrue(algo.getTempsExecution() >= 0);
    }

    @Test
    public void testGetCircuit() {
        AlgoGenetiqueHybride algo = new AlgoGenetiqueHybride(tableauVilles2D);
        Villes villes = algo.getCircuit();
        
        assertNotNull(villes);
        List<Ville> circuit = villes.getVilles();
        
        assertEquals(5, circuit.size());
        assertEquals(circuit.get(0).getId(), circuit.get(circuit.size() - 1).getId());
        
        Set<Integer> idsCircuit = new HashSet<>();
        for (int i = 0; i < circuit.size() - 1; i++) {
            idsCircuit.add(circuit.get(i).getId());
        }
        
        Set<Integer> idsOriginaux = new HashSet<>();
        for (Ville ville : tableauVilles2D.getTableauVille()) {
            idsOriginaux.add(ville.getId());
        }
        
        assertEquals(idsOriginaux, idsCircuit);
    }

    @Test
    public void testGetDistanceTotale() {
        AlgoGenetiqueHybride algo = new AlgoGenetiqueHybride(tableauVilles2D);
        double distance = algo.getDistanceTotale();
        
        assertTrue(distance > 0);
        assertFalse(Double.isInfinite(distance));
        assertFalse(Double.isNaN(distance));
    }

    @Test
    public void testGetTempsExecution() {
        AlgoGenetiqueHybride algo = new AlgoGenetiqueHybride(tableauVilles2D);
        long temps = algo.getTempsExecution();
        
        assertTrue(temps >= 0);
    }

    @Test
    public void testGetNombreVilles() {
        AlgoGenetiqueHybride algo2D = new AlgoGenetiqueHybride(tableauVilles2D);
        AlgoGenetiqueHybride algo3D = new AlgoGenetiqueHybride(tableauVilles3D);
        
        assertEquals(4, algo2D.getNombreVilles());
        assertEquals(3, algo3D.getNombreVilles());
    }

    @Test
    public void testToString() {
        AlgoGenetiqueHybride algo = new AlgoGenetiqueHybride(tableauVilles2D);
        String description = algo.toString();
        
        assertNotNull(description);
        assertTrue(description.contains("AlgoGenetiqueHybride"));
        assertTrue(description.contains("villes"));
    }

    @Test
    public void testCircuitPetit() {
        AlgoGenetiqueHybride algo = new AlgoGenetiqueHybride(tableauPetit);
        
        assertEquals(2, algo.getNombreVilles());
        List<Ville> circuit = algo.getCircuit().getVilles();
        assertEquals(3, circuit.size());
        
        // Circuit optimal connu pour 2 villes
        double distanceAttendue = 2 * Math.sqrt(2);
        assertEquals(distanceAttendue, algo.getDistanceTotale(), 0.001);
    }

    @Test
    public void testStabilite() {
        AlgoGenetiqueHybride algo1 = new AlgoGenetiqueHybride(tableauVilles2D);
        AlgoGenetiqueHybride algo2 = new AlgoGenetiqueHybride(tableauVilles2D);
        
        // Vérifier que les deux circuits ont la même taille
        assertEquals(algo1.getCircuit().getVilles().size(), 
                     algo2.getCircuit().getVilles().size());
        
        // Les distances peuvent varier mais doivent être positives
        assertTrue(algo1.getDistanceTotale() > 0);
        assertTrue(algo2.getDistanceTotale() > 0);
    }

    @Test
    public void testCircuitHamiltonien() {
        AlgoGenetiqueHybride algo = new AlgoGenetiqueHybride(tableauVilles2D);
        List<Ville> circuit = algo.getCircuit().getVilles();
        
        Set<Integer> villesVisitees = new HashSet<>();
        for (int i = 0; i < circuit.size() - 1; i++) {
            Ville ville = circuit.get(i);
            assertFalse("Ville " + ville.getId() + " apparaît plus d'une fois", 
                        villesVisitees.contains(ville.getId()));
            villesVisitees.add(ville.getId());
        }
        
        assertEquals(tableauVilles2D.getTableauVille().size(), villesVisitees.size());
    }

    @Test
    public void testTypeVillesCoherent() {
        AlgoGenetiqueHybride algo2D = new AlgoGenetiqueHybride(tableauVilles2D);
        List<Ville> circuit2D = algo2D.getCircuit().getVilles();
        
        for (Ville ville : circuit2D) {
            assertTrue(ville instanceof Ville2D);
        }
        
        AlgoGenetiqueHybride algo3D = new AlgoGenetiqueHybride(tableauVilles3D);
        List<Ville> circuit3D = algo3D.getCircuit().getVilles();
        
        for (Ville ville : circuit3D) {
            assertTrue(ville instanceof Ville3D);
        }
    }

    @Test
    public void testCircuitFerme() {
        AlgoGenetiqueHybride algo = new AlgoGenetiqueHybride(tableauVilles2D);
        List<Ville> circuit = algo.getCircuit().getVilles();
        
        assertTrue(circuit.size() > 0);
        assertEquals(circuit.get(0).getId(), circuit.get(circuit.size() - 1).getId());
    }
}