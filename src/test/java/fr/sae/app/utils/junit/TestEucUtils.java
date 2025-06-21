package fr.sae.app.utils.junit;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.List;

import org.junit.Test;

import fr.sae.app.DistanceVille;
import fr.sae.app.EucUtils;
import fr.sae.app.Ville2D;

public class TestEucUtils {

	@Test
	public void testDistanceEntreDeuxPoints() {

		Ville2D v1 = new Ville2D(1, 3, 4);
		Ville2D v2 = new Ville2D(2, 7, 1);
		//Test la distance entre les Villes2D v1 et v2
		assertEquals(5, EucUtils.distanceEntreDeuxPoints(v1, v2), 0);

		v1 = new Ville2D(1, 0, 0);
		v2 = new Ville2D(2, 6, 8);
		assertEquals(10, EucUtils.distanceEntreDeuxPoints(v1, v2), 0);

		v1 = new Ville2D(1, 1, 2);
		v2 = new Ville2D(2, 4, 6);
		assertEquals(5, EucUtils.distanceEntreDeuxPoints(v1, v2), 0);

	}

	@Test
	public void testPointPlusProche() {
        // Point de départ
        Ville2D depart = new Ville2D(1, 0, 0);

        // Liste de villes autour
        Ville2D ville1 = new Ville2D(2, 3, 4); // distance = 5
        Ville2D ville2 = new Ville2D(3, 6, 8); // distance = 10
        Ville2D ville3 = new Ville2D(4, 1, 1); // distance ≈ 1.41

        List<Ville2D> villes = Arrays.asList(ville1, ville2, ville3);

        // Appel de la méthode à tester
        DistanceVille resultat = EucUtils.pointPlusProche(depart, villes);

        // Vérification
        assertTrue(resultat.getVille() instanceof Ville2D);
        Ville2D villeProche = resultat.getVille(Ville2D.class);
        assertEquals(4, villeProche.getId(),0);
        assertEquals(Math.sqrt(2), resultat.getDistance(), 0);
		

	}
	
	@Test
	public void testPointPlusLoin() {
        // Point de départ
        Ville2D depart = new Ville2D(1, 0, 0);

        // Liste de villes autour
        Ville2D ville1 = new Ville2D(2, 3, 4); // distance = 5
        Ville2D ville2 = new Ville2D(3, 6, 8); // distance = 10
        Ville2D ville3 = new Ville2D(4, 1, 1); // distance ≈ 1.41

        List<Ville2D> villes = Arrays.asList(ville1, ville2, ville3);

        // Appel de la méthode à tester
        Ville2D resultat = EucUtils.pointPlusLoin(depart, villes);

        // Vérification
        assertEquals(3, resultat.getId(),0);		
	}

}
