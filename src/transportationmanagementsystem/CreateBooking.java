
package transportationmanagementsystem;
import java.util.ArrayList;
import java.util.UUID;

public class CreateBooking {

    public Shipment createBooking(ArrayList<Shipment> shipments,
                                  String fromCity, String toCity,
                                  double cargoWeight, String deliveryDate) {

        double distance = calculateDistance(fromCity, toCity);
        double shippingCost = calculateShippingCost(cargoWeight, distance);
        String trackingNumber = generateTrackingNumber();

        Shipment shipment = new Shipment(trackingNumber, fromCity, toCity,
                                         cargoWeight, distance,
                                         shippingCost, deliveryDate);

        if (shipment.validateInput()) {
            shipment.confirmBooking();
            shipments.add(shipment);
            return shipment;
        }
        System.out.println("Booking failed. Invalid information.");
        return null;
    }

    public double calculateDistance(String from, String to) {
        if (from.equalsIgnoreCase("Jeddah") && to.equalsIgnoreCase("Riyadh")) return 950;
        if (from.equalsIgnoreCase("Riyadh") && to.equalsIgnoreCase("Jeddah")) return 950;

        if (from.equalsIgnoreCase("Jeddah") && to.equalsIgnoreCase("Makkah")) return 80;
        if (from.equalsIgnoreCase("Makkah") && to.equalsIgnoreCase("Jeddah")) return 80;

        if (from.equalsIgnoreCase("Riyadh") && to.equalsIgnoreCase("Dammam")) return 410;
        if (from.equalsIgnoreCase("Dammam") && to.equalsIgnoreCase("Riyadh")) return 410;

        return 0;
    }

    public double calculateShippingCost(double cargoWeight, double distance) {
        return 20 + (cargoWeight * 2) + (distance * 0.5);
    }

    public String generateTrackingNumber() {
        return "TRK-" + UUID.randomUUID().toString().substring(0, 8);
    }
}