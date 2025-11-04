import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.After;
import org.junit.Test;

public class PropertyTestStudent {

    private Property property;

    @Before
    public void setUp() {

        property = new Property("TestHouse", "CityX", 1500, "OwnerX");
    }

    @After
    public void tearDown() {
        property = null;
    }

    @Test
    public void testGetThePropertyName() {
        assertEquals("TestHouse", property.getPropertyName());
    }

    @Test
    public void testGetTheNameOfTheCity() {
        assertEquals("CityX", property.getCity());
    }

    @Test
    public void testGetTheOwner() {
        assertEquals("OwnerX", property.getOwner());
    }

    @Test
    public void testGetTheRentAmount() {
        assertEquals(1500.0, property.getRentAmount(), 0.001);
    }

    @Test
    public void testToString() {
        assertEquals("TestHouse,CityX,OwnerX,1500.0", property.toString());
    }

    @Test
    public void testDefaultOfThePlot() {

        assertEquals(0, property.getPlot().getX());
        assertEquals(0, property.getPlot().getY());
        assertEquals(1, property.getPlot().getWidth());
        assertEquals(1, property.getPlot().getDepth());
    }
}
