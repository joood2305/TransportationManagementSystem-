
package transportationmanagementsystem;

import java.util.ArrayList;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;


public class ViewShipmentDetailsTest {
    
    private ViewShipmentDetails viewer;
    private ArrayList<Shipment> shipments;
    private Shipment shipment;
    
    
    public ViewShipmentDetailsTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    
    @Before
    public void setUp() {
        
        viewer = new ViewShipmentDetails();
        shipments = new ArrayList<>();
        shipment = new Shipment("TRK-1234", "Jeddah", "Riyadh", 50, 950, 595, "2026-12-20");
        shipments.add(shipment);
    }
    
    
    @After
    public void tearDown() {
    }
    
    
    
    //checks that a valid tracking number returns the shipment details
    @Test
    public void testGetDetailsValidTrackingNumber() {
        
        String details = viewer.getDetails(shipments, "TRK-1234");

        assertNotNull(details);
        assertEquals(shipment.getDetails(), details);
    }

    
    
    //checks that the details contain the shipment info (cities, cost, date, status)
    @Test
    public void testGetDetailsContainsShipmentInfo() {
        
        String details = viewer.getDetails(shipments, "TRK-1234");

        assertTrue(details.contains("TRK-1234"));
        assertTrue(details.contains("Jeddah"));
        assertTrue(details.contains("Riyadh"));
        assertTrue(details.contains("595.0 SAR"));
        assertTrue(details.contains("2026-12-20"));
        assertTrue(details.contains("Pending"));
    }

    
    
    //checks that an invalid tracking number (unknown, null, empty, or spaces only) returns null
    @Test
    public void testGetDetailsInvalidTrackingNumber() {
        
        assertNull(viewer.getDetails(shipments, "TRK-0000"));
        assertNull(viewer.getDetails(shipments, null));
        assertNull(viewer.getDetails(shipments, ""));
        assertNull(viewer.getDetails(shipments, "   "));
    }

    
    
    //checks that a null or empty shipment list returns null without crashing
    @Test
    public void testGetDetailsNullOrEmptyList() {
        
        assertNull(viewer.getDetails(null, "TRK-1234"));
        assertNull(viewer.getDetails(new ArrayList<Shipment>(), "TRK-1234"));
    }

    
    
    //checks that spaces around the tracking number do not affect the search
    @Test
    public void testGetDetailsTrimsTrackingNumber() {
        
        assertNotNull(viewer.getDetails(shipments, "  TRK-1234  "));
    }

    
    
    //checks that the details show the new status after it is updated
    @Test
    public void testGetDetailsShowsUpdatedStatus() {
        
        shipment.updateStatus(ShipmentStatus.Delivered);

        String details = viewer.getDetails(shipments, "TRK-1234");

        assertTrue(details.contains("Delivered"));
    }

    
    
    //checks that findShipment returns the same shipment object from the list
    @Test
    public void testFindShipmentReturnsCorrectShipment() {
        
        assertSame(shipment, viewer.findShipment(shipments, "TRK-1234"));
    }

    
    
    //checks that the correct shipment is returned when the list has several shipments
    @Test
    public void testGetDetailsWithMultipleShipments() {
        
        Shipment second = new Shipment("TRK-5678", "Riyadh", "Dammam", 20, 410, 225, "2026-12-25");
        shipments.add(second);

        String details = viewer.getDetails(shipments, "TRK-5678");

        assertNotNull(details);
        assertTrue(details.contains("TRK-5678"));
        assertTrue(details.contains("Dammam"));
        assertFalse(details.contains("TRK-1234"));
    }

    
    
}
