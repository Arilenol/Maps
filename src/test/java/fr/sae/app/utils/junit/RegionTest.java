package fr.sae.app.utils.junit;
import static org.junit.Assert.assertEquals;


import org.junit.Test;

import fr.sae.app.Region;


public class RegionTest {

    @Test
    public void testRegionConstructorAndGetters() {
        Region region = new Region("Auvergne", 45, 50, 3, 7);

        assertEquals("Auvergne", region.getnomRegion());
        assertEquals(45, region.getlatitudeMin());
        assertEquals(50, region.getlatitudeMax());
        assertEquals(3, region.getlongitudeMin());
        assertEquals(7, region.getlongitudeMax());
    }

    @Test
    public void testToString() {
        Region region = new Region("Rhône-Alpes", 44, 48, 4, 8);
        assertEquals("Rhône-Alpes", region.toString());
    }
}
