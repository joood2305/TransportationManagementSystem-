
package transportationmanagementsystem;



public class Shipment {

    private String trackingNumber;
    private double cargoWeight;
    private double distance;
    private double shippingCost;
    private String deliveryDate;
    private ShipmentStatus status;

    public Shipment(String trackingNumber,
                    double cargoWeight,
                    double distance,
                    double shippingCost,
                    String deliveryDate) {

        this.trackingNumber = trackingNumber;
        this.cargoWeight = cargoWeight;
        this.distance = distance;
        this.shippingCost = shippingCost;
        this.deliveryDate = deliveryDate;
        this.status = ShipmentStatus.Pending;
    }

    public boolean validateInput() {

        return trackingNumber != null
                && !trackingNumber.isEmpty()
                && cargoWeight > 0
                && distance > 0
                && shippingCost >= 0;
    }

    public void confirmBooking() {

        if (validateInput()) {
            System.out.println("Booking confirmed successfully!");
        } else {
            System.out.println("Invalid shipment information.");
        }
    }

    public ShipmentStatus getStatus() {
        return status;
    }

    public void updateStatus(ShipmentStatus status) {
        this.status = status;
    }
}
