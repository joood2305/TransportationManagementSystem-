package transportationmanagementsystem;

import java.util.ArrayList;
import java.util.UUID;

public class CreateBooking {

    public String getCityName(int number) {
        if (number == 1) return "Jeddah";
        if (number == 2) return "Riyadh";
        if (number == 3) return "Makkah";
        if (number == 4) return "Dammam";
        return "";
    }

    public String getCargoName(int cargoType) {
        if (cargoType == 1) return "Documents";
        if (cargoType == 2) return "Clothes";
        if (cargoType == 3) return "Electronics";
        if (cargoType == 4) return "Furniture";
        if (cargoType == 5) return "Building Materials";
        return "";
    }

    public double getWeightFromCargoType(int cargoType) {
        if (cargoType == 1) return 5;
        if (cargoType == 2) return 20;
        if (cargoType == 3) return 50;
        if (cargoType == 4) return 200;
        if (cargoType == 5) return 1000;
        return 0;
    }

   public double calculateDistance(String from, String to) {
    if (from.equals("Jeddah") && to.equals("Riyadh")) return 950;
    if (from.equals("Jeddah") && to.equals("Makkah")) return 80;
    if (from.equals("Jeddah") && to.equals("Dammam")) return 1330;

    if (from.equals("Riyadh") && to.equals("Jeddah")) return 950;
    if (from.equals("Riyadh") && to.equals("Makkah")) return 870;
    if (from.equals("Riyadh") && to.equals("Dammam")) return 410;

    if (from.equals("Makkah") && to.equals("Jeddah")) return 80;
    if (from.equals("Makkah") && to.equals("Riyadh")) return 870;
    if (from.equals("Makkah") && to.equals("Dammam")) return 1280;

    if (from.equals("Dammam") && to.equals("Jeddah")) return 1330;
    if (from.equals("Dammam") && to.equals("Riyadh")) return 410;
    if (from.equals("Dammam") && to.equals("Makkah")) return 1280;

    return 0;
}

    public double calculateShippingCost(double cargoWeight, double distance) {
        return 20 + (cargoWeight * 2) + (distance * 0.5);
    }

    public String generateTrackingNumber() {
        return "TRK-" + UUID.randomUUID().toString().substring(0, 8);
    }

    
public Shipment createBooking(ArrayList<Shipment> shipments, String fromCity, String toCity, int cargoType, int quantity, String deliveryDate) {

    double cargoWeight = getWeightFromCargoType(cargoType) * quantity;

    double distance = calculateDistance(fromCity, toCity);
    double shippingCost = calculateShippingCost(cargoWeight, distance);
    String trackingNumber = generateTrackingNumber();

    Shipment shipment = new Shipment(trackingNumber, fromCity, toCity, cargoWeight, distance, shippingCost, deliveryDate);

    if (cargoWeight > 0 && shipment.validateInput()) {
        shipment.confirmBooking();
        shipments.add(shipment);
        return shipment;
    } else {
        System.out.println("Booking failed. Invalid information.");
        return null;
    }
}
}
