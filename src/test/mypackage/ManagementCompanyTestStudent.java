import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.After;
import org.junit.Test;

public class ManagementCompanyTestStudent {

    private ManagementCompany managementcompany;
    private Property property1;
    private Property property2;

    @Before
    public void setUp() {
        // Create a management company
        managementcompany = new ManagementCompany("MyMgmt", "12345", 10);


        property1 = new Property("House1", "CityA", 1000, "Owner1", 0, 0, 2, 2);


        property2 = new Property("House2", "CityB", 2000, "Owner2", 3, 3, 2, 2);
    }

    @After
    public void tearDown() {
        managementcompany = null;
        property1 = null;
        property2 = null;
    }

    @Test
    public void testAddProperty() {
        int index1 = managementcompany.addProperty(property1);
        int index2 = managementcompany.addProperty(property2);

        assertEquals(0, index1);
        assertEquals(1, index2);
        assertEquals(2, managementcompany.getPropertiesCount());
    }

    @Test
    public void testTotalOfRent() {
        managementcompany.addProperty(property1);
        managementcompany.addProperty(property2);


        assertEquals(3000.0, managementcompany.getTotalRent(), 0.001);
    }

    @Test
    public void testGetHighestRentProperty() {
        managementcompany.addProperty(property1);
        managementcompany.addProperty(property2);


        assertEquals(property2, managementcompany.getHighestRentPropperty());
    }
}
