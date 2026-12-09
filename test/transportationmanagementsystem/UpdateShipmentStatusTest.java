package transportationmanagementsystem;

import static org.junit.Assert.*;
import java.util.ArrayList;
import org.junit.Before;
import org.junit.Test;

public class UpdateShipmentStatusTest {

    private UpdateShipmentStatus updater;
    private ArrayList<Shipment> shipments;
    private Shipment shipment;

    @Before
    public void setUp() {
        updater = new UpdateShipmentStatus();
        shipments = new ArrayList<>();
        shipment = new Shipment("TRK-1234", "Jeddah", "Riyadh", 50, 950, 595, "2026-12-20");
        shipments.add(shipment);
    }

    @Test
    public void testUpdateToInTransit() {
        boolean result = updater.update(shipments, "TRK-1234", ShipmentStatus.InTransit);

        assertTrue(result);
        assertEquals(ShipmentStatus.InTransit, shipment.getStatus());
    }

    @Test
    public void testUpdateToDelivered() {
        boolean result = updater.update(shipments, "TRK-1234", ShipmentStatus.Delivered);

        assertTrue(result);
        assertEquals(ShipmentStatus.Delivered, shipment.getStatus());
    }

    @Test
    public void testUpdateToSameStatus() {
        boolean result = updater.update(shipments, "TRK-1234", ShipmentStatus.Pending);

        assertFalse(result);
        assertEquals(ShipmentStatus.Pending, shipment.getStatus());
    }

    @Test
    public void testUpdateUnknownTrackingNumber() {
        boolean result = updater.update(shipments, "TRK-0000", ShipmentStatus.Delivered);

        assertFalse(result);
        assertEquals(ShipmentStatus.Pending, shipment.getStatus());
    }

    @Test
    public void testUpdateNullStatus() {
        boolean result = updater.update(shipments, "TRK-1234", null);

        assertFalse(result);
        assertEquals(ShipmentStatus.Pending, shipment.getStatus());
    }

    @Test
    public void testUpdateTrimsTrackingNumber() {
        boolean result = updater.update(shipments, "  TRK-1234  ", ShipmentStatus.InTransit);

        assertTrue(result);
        assertEquals(ShipmentStatus.InTransit, shipment.getStatus());
    }
}
