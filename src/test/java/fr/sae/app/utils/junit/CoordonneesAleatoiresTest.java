package fr.sae.app.utils.junit;


import static org.junit.Assert.assertNotNull;

import java.util.ArrayList;


import org.junit.Test;


import fr.sae.app.Ville2D;

import fr.sae.app.utils.CoordoneesAleatoires;
public class CoordonneesAleatoiresTest {

    @Test
    public void testGenererCoordonneesAleatoiresNotNull() {
        ArrayList<Ville2D> villes = new ArrayList<>();
        villes = CoordoneesAleatoires.CoordoneesAleatoires2DListe(villes,10);
        assertNotNull("La liste générée ne doit pas être null",villes);
    }
}