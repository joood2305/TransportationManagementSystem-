
package transportationmanagementsystem;

public class Shipment {
    private String trackingNumber;
    private String fromCity;
    private String toCity;
    private double cargoWeight;
    private double distance;
    private double shippingCost;
    private String deliveryDate;
    private ShipmentStatus status;

    public Shipment(String trackingNumber, String fromCity, String toCity,
                    double cargoWeight, double distance, double shippingCost,
                    String deliveryDate) {
        this.trackingNumber = trackingNumber;
        this.fromCity = fromCity;
        this.toCity = toCity;
        this.cargoWeight = cargoWeight;
        this.distance = distance;
        this.shippingCost = shippingCost;
        this.deliveryDate = deliveryDate;
        this.status = ShipmentStatus.Pending;
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public String getFromCity() {
        return fromCity;
    }

    public String getToCity() {
        return toCity;
    }

    public double getCargoWeight() {
        return cargoWeight;
    }

    public double getDistance() {
        return distance;
    }

    public double getShippingCost() {
        return shippingCost;
    }

    public String getDeliveryDate() {
        return deliveryDate;
    }

    public ShipmentStatus getStatus() {
        return status;
    }

    public boolean validateInput() {
        if (cargoWeight <= 0) {
            return false;
        }
        if (distance <= 0) {
            return false;
        }
        if (deliveryDate == null || deliveryDate.equals("")) {
            return false;
        }
        return true;
    }

    public void confirmBooking() {
        // الحجز تأكد
    }

    public void updateStatus(ShipmentStatus newStatus) {
        this.status = newStatus;
    }

    public String getDetails() {
        return "Tracking No : " + trackingNumber + "\n"
             + "From        : " + fromCity + "\n"
             + "To          : " + toCity + "\n"
             + "Weight      : " + cargoWeight + " kg\n"
             + "Distance    : " + distance + " km\n"
             + "Cost        : " + shippingCost + " SAR\n"
             + "Delivery    : " + deliveryDate + "\n"
             + "Status      : " + status;
    }
}