
package transportationmanagementsystem;

import java.util.ArrayList;

public class ViewShipmentDetails {
    
    // Finds a shipment by its tracking number, or returns null if not found
    public Shipment findShipment(ArrayList<Shipment> shipments, String trackingNumber) {

        if (shipments == null || trackingNumber == null || trackingNumber.trim().isEmpty()) 
            return null;
        

        return Shipment.findByTrackingNumber(shipments, trackingNumber);
    }

    
    // Returns the shipment details as text, or null if the shipment is not found
    public String getDetails(ArrayList<Shipment> shipments, String trackingNumber) {

        Shipment shipment = findShipment(shipments, trackingNumber);

        if (shipment == null) 
            return null;
        

        return shipment.getDetails();
    }
    
}
