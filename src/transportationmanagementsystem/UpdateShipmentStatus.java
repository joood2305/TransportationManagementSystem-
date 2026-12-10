package transportationmanagementsystem;

import java.util.ArrayList;


public class UpdateShipmentStatus {

    public Shipment findShipment(ArrayList<Shipment> shipments, String trackingNumber) {
        if (shipments == null || trackingNumber == null) return null;

        String wanted = trackingNumber.trim();
        for (Shipment s : shipments) {
            if (s.getTrackingNumber().equals(wanted)) return s;
        }
        return null;
    }

    
    public boolean update(ArrayList<Shipment> shipments, String trackingNumber, ShipmentStatus newStatus) {
        if (newStatus == null) return false;

        Shipment shipment = findShipment(shipments, trackingNumber);
        if (shipment == null) return false;

        if (shipment.getStatus() == newStatus) return false;

        shipment.updateStatus(newStatus);
        return true;
    }
}
