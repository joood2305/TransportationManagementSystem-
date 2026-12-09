package transportationmanagementsystem;

import static org.junit.Assert.*;
import java.util.ArrayList;
import org.junit.Before;
import org.junit.Test;

public class CreateBookingTest {

    private CreateBooking booking;
    private ArrayList<Shipment> shipments;

    @Before
    public void setUp() {
        booking = new CreateBooking();
        shipments = new ArrayList<>();
    }

    @Test
    public void testCreateBookingValid() {
        // Documents (5 kg) x 10 = 50 kg
        Shipment s = booking.createBooking(shipments, "Jeddah", "Riyadh", 1, 10, "2026-12-20");

        assertNotNull(s);
        assertEquals(ShipmentStatus.Pending, s.getStatus());
        assertEquals(950.0, s.getDistance(), 0.001);
        assertEquals(50.0, s.getCargoWeight(), 0.001);
        assertEquals(595.0, s.getShippingCost(), 0.001);
    }

    @Test
    public void testCreateBookingAddsToList() {
        booking.createBooking(shipments, "Jeddah", "Makkah", 2, 1, "2026-12-20");

        assertEquals(1, shipments.size());
    }

    @Test
    public void testCreateBookingUnknownRoute() {
        Shipment s = booking.createBooking(shipments, "Jeddah", "Dammam", 1, 1, "2026-12-20");

        assertNull(s);
        assertEquals(0, shipments.size());
    }

    @Test
    public void testCreateBookingInvalidCategory() {
        // النوع 6 غير موجود
        Shipment s = booking.createBooking(shipments, "Jeddah", "Riyadh", 6, 1, "2026-12-20");

        assertNull(s);
        assertEquals(0, shipments.size());
    }

    @Test
    public void testCreateBookingZeroCategory() {
        Shipment s = booking.createBooking(shipments, "Jeddah", "Riyadh", 0, 1, "2026-12-20");

        assertNull(s);
    }
}