
package transportationmanagementsystem;


import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author layan
 */
public class TrackShipmentTest {

    private TrackShipment tracker;
    private List<Shipment> shipments;
    private Shipment validShipment;
@Before
    public void setUp() {
        tracker = new TrackShipment();
        shipments = new ArrayList<>();

        validShipment = new Shipment(
                "TRK-1001",
                "Jeddah",
                "Riyadh",
                15.5,
                120.0,
                250.0,
                "2026-12-15"
        );
        shipments.add(validShipment);
    }

    @Test
    public void testTrackValidShipmentReturnsPendingInitially() {
        ShipmentStatus status = tracker.track(shipments, "TRK-1001");
        assertEquals(ShipmentStatus.Pending, status);
    }

    @Test
    public void testTrackShipmentAfterStatusUpdate() {
        validShipment.updateStatus(ShipmentStatus.InTransit);
        ShipmentStatus updatedStatus = tracker.refreshShipmentStatus(shipments, "TRK-1001");
        assertEquals(ShipmentStatus.InTransit, updatedStatus);
    }

    @Test
    public void testTrackInvalidTrackingNumberReturnsNull() {
        ShipmentStatus status = tracker.track(shipments, "INVALID-999");
        assertNull(status);
    }

    @Test
    public void testTrackEmptyTrackingNumberReturnsNull() {
        ShipmentStatus status = tracker.track(shipments, "");
        assertNull(status);
    }
}