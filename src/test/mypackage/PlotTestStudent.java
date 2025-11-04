import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.After;
import org.junit.Test;

public class PlotTestStudent {

    private Plot plotDefault;
    private Plot plot1;
    private Plot plot2;

    @Before
    public void setUp() {

        plotDefault = new Plot();


        plot1 = new Plot(1, 1, 4, 4);
        plot2 = new Plot(2, 2, 2, 2);
    }

    @After
    public void tearDown() {
        plotDefault = null;
        plot1 = null;
        plot2 = null;
    }

    @Test
    public void testDefaultOfTheConstructor() {
        assertEquals(0, plotDefault.getX());
        assertEquals(0, plotDefault.getY());
        assertEquals(1, plotDefault.getWidth());
        assertEquals(1, plotDefault.getDepth());
    }

    @Test
    public void testParameterizedConstructor() {
        assertEquals(1, plot1.getX());
        assertEquals(1, plot1.getY());
        assertEquals(4, plot1.getWidth());
        assertEquals(4, plot1.getDepth());
    }

    @Test
    public void testOverlaps() {
        assertTrue(plot1.overlaps(plot2));
        assertFalse(plotDefault.overlaps(plot1));
    }

    @Test
    public void testEncompasses() {
        assertTrue(plot1.encompasses(plot2));
        assertFalse(plot2.encompasses(plot1));
    }

    @Test
    public void testToString() {
        assertEquals("1,1,4,4", plot1.toString());
        assertEquals("0,0,1,1", plotDefault.toString());
    }
}
