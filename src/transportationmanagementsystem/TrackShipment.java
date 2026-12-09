
package transportationmanagementsystem;

import java.util.List;

public class TrackShipment {
public Shipment findShipmentByTrackingNumber(List<Shipment> shipments, String trackingNumber) {
        if (trackingNumber == null  || trackingNumber.trim().isEmpty()||  shipments == null) {
            return null;
        }

        for (Shipment shipment : shipments) {
            if (shipment != null && shipment.getTrackingNumber() != null
                    && trackingNumber.equals(shipment.getTrackingNumber())) {
                return shipment;
            }
        }

        return null;
    }

    public ShipmentStatus track(List<Shipment> shipments, String trackingNumber) {
        Shipment shipment = findShipmentByTrackingNumber(shipments, trackingNumber);
        if (shipment == null) {
            System.out.println("Invalid tracking number. Shipment not found.");
            return null;
        }

        ShipmentStatus currentStatus = shipment.getStatus();
        System.out.println("Tracking Number: " + trackingNumber + " | Current Status: " + currentStatus);
        return currentStatus;
    }

    public ShipmentStatus refreshShipmentStatus(List<Shipment> shipments, String trackingNumber) {
        return track(shipments, trackingNumber);
    }
}
