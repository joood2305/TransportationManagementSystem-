
package transportationmanagementsystem;


public class CreateBooking {

    public Shipment createBooking(String trackingNumber,
                                  double cargoWeight,
                                  double distance,
                                  double shippingCost,
                                  String deliveryDate) {

        Shipment shipment = new Shipment(
                trackingNumber,
                cargoWeight,
                distance,
                shippingCost,
                deliveryDate
        );

        if (shipment.validateInput()) {
            shipment.confirmBooking();
            return shipment;
        } else {
            System.out.println("Booking failed. Invalid information.");
            return null;
        }
    }
}
