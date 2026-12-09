package transportationmanagementsystem;

import java.util.ArrayList;

/**
 * Update Shipment Status logic.
 * Lets an employee change a shipment's status to Pending, InTransit, or Delivered.
 */
public class UpdateShipmentStatus {

    /** Finds the shipment with this tracking number, or returns null if there isn't one. */
    public Shipment findShipment(ArrayList<Shipment> shipments, String trackingNumber) {
        if (shipments == null || trackingNumber == null) return null;

        String wanted = trackingNumber.trim();
        for (Shipment s : shipments) {
            if (s.getTrackingNumber().equals(wanted)) return s;
        }
        return null;
    }

    /**
     * Changes the status of the shipment with this tracking number.
     * Returns true if the status was changed, false if the shipment was not found,
     * the new status is missing, or the shipment already has that status.
     */
    public boolean update(ArrayList<Shipment> shipments, String trackingNumber, ShipmentStatus newStatus) {
        if (newStatus == null) return false;

        Shipment shipment = findShipment(shipments, trackingNumber);
        if (shipment == null) return false;

        if (shipment.getStatus() == newStatus) return false;

        shipment.updateStatus(newStatus);
        return true;
    }
}
