package transportationmanagementsystem;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class CreateBookingTest {

    private CreateBooking booking;

    @Before
    public void setUp() {
        booking = new CreateBooking();
    }

    @Test
    public void testCreateBookingValid() {
        // setup
        String trackingNumber = "TRK001";
        double cargoWeight = 100.0;
        double distance = 250.0;
        double shippingCost = 500.0;
        String deliveryDate = "2026-12-20";

        // calling
        Shipment shipment = booking.createBooking(trackingNumber, cargoWeight,
                distance, shippingCost, deliveryDate);

        // assertion
        assertNotNull(shipment);
        assertTrue(shipment.validateInput());
        assertEquals(ShipmentStatus.Pending, shipment.getStatus());
    }

    @Test
    public void testCreateBookingZeroShippingCost() {
        // shippingCost = 0 is allowed (shippingCost >= 0)
        Shipment shipment = booking.createBooking("TRK002", 50.0, 100.0,
                0.0, "2026-12-20");

        assertNotNull(shipment);
        assertEquals(ShipmentStatus.Pending, shipment.getStatus());
    }

    @Test
    public void testCreateBookingNullTrackingNumber() {
        Shipment shipment = booking.createBooking(null, 100.0, 250.0,
                500.0, "2026-12-20");

        assertNull(shipment);
    }

    @Test
    public void testCreateBookingEmptyTrackingNumber() {
        Shipment shipment = booking.createBooking("", 100.0, 250.0,
                500.0, "2026-12-20");

        assertNull(shipment);
    }

    @Test
    public void testCreateBookingZeroWeight() {
        Shipment shipment = booking.createBooking("TRK003", 0.0, 250.0,
                500.0, "2026-12-20");

        assertNull(shipment);
    }

    @Test
    public void testCreateBookingNegativeWeight() {
        Shipment shipment = booking.createBooking("TRK004", -10.0, 250.0,
                500.0, "2026-12-20");

        assertNull(shipment);
    }

    @Test
    public void testCreateBookingZeroDistance() {
        Shipment shipment = booking.createBooking("TRK005", 100.0, 0.0,
                500.0, "2026-12-20");

        assertNull(shipment);
    }

    @Test
    public void testCreateBookingNegativeDistance() {
        Shipment shipment = booking.createBooking("TRK006", 100.0, -5.0,
                500.0, "2026-12-20");

        assertNull(shipment);
    }

    @Test
    public void testCreateBookingNegativeShippingCost() {
        Shipment shipment = booking.createBooking("TRK007", 100.0, 250.0,
                -1.0, "2026-12-20");

        assertNull(shipment);
    }
}