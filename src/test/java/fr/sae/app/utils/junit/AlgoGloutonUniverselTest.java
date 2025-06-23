package fr.sae.app.utils.junit;
import static org.junit.Assert.assertEquals;

import static org.junit.Assert.assertTrue;

import org.junit.Test;

import fr.sae.app.TableauVilles;
import fr.sae.app.Ville2D;
import fr.sae.app.Villes;
import fr.sae.app.utils.AlgoGloutonUniversel;

public class AlgoGloutonUniverselTest {

    @Test
    public void testCheminCorrectPour3Villes() {
        Ville2D v1 = new Ville2D(1, 0, 0);
        Ville2D v2 = new Ville2D(2, 3, 0);
        Ville2D v3 = new Ville2D(3, 0, 4);

        TableauVilles tv = new TableauVilles();
        tv.ajouterVille(v1);
        tv.ajouterVille(v2);
        tv.ajouterVille(v3);

        AlgoGloutonUniversel algo = new AlgoGloutonUniversel(tv);

        Villes chemin = algo.getCircuit();
        assertEquals(4, chemin.size()); // 3 villes + retour à la première

        assertEquals(v1, chemin.get(0));
        assertEquals(v1, chemin.get(chemin.size() - 1)); // retour au départ

        assertTrue(algo.getDistanceTotale() > 0);
        assertTrue(algo.getTempsExecution() >= 0);
    }
}
