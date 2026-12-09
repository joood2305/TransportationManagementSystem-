package transportationmanagementsystem;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;
import transportationmanagementsystem.CreateBooking;
import transportationmanagementsystem.CreateBooking;
import transportationmanagementsystem.CreateBooking;
import transportationmanagementsystem.Shipment;
import transportationmanagementsystem.Shipment;
import transportationmanagementsystem.Shipment;
import transportationmanagementsystem.ShipmentStatus;
import transportationmanagementsystem.ShipmentStatus;
import transportationmanagementsystem.ShipmentStatus;
import transportationmanagementsystem.TransportationManagementSystem;
import transportationmanagementsystem.TransportationManagementSystem;
import transportationmanagementsystem.TransportationManagementSystem;

/**
 * Customer main class.
 * Functions: Create Shipment, View My Shipments, Track Shipment.
 */
public class Customer {

    private static int nextId = 1;

    private final int customerId;
    private final String name;
    private final CreateBooking booking = new CreateBooking();
    private final TrackShipment tracker = new TrackShipment();            // Track Shipment logic (teammate 3)
    private final ArrayList<Shipment> myShipments = new ArrayList<>();   // this customer's own shipments

    public Customer(String name) {
        this.customerId = nextId++;
        this.name = name;
    }

    public int getCustomerId() { return customerId; }

    public String getName() { return name; }

    public ArrayList<Shipment> getMyShipments() { return myShipments; }

    // ------------------------------------------------------------------ menu

    public void start(Scanner sc, ArrayList<Shipment> shipments) {
        while (true) {
            System.out.println("\n===== Customer Menu (" + name + ") =====");
            System.out.println("1. Create Shipment");
            System.out.println("2. View My Shipments");
            System.out.println("3. Track Shipment");
            System.out.println("0. Back");
            int choice = TransportationManagementSystem.readInt(sc, "Choose: ", 0, 3);

            if (choice == 1) createShipment(sc, shipments);
            else if (choice == 2) viewMyShipments();
            else if (choice == 3) trackShipment(sc, shipments);
            else return;
        }
    }

    // --------------------------------------------------------- Create Shipment

    /** Books one or more shipments, then prints the details of everything booked. */
    public void createShipment(Scanner sc, ArrayList<Shipment> shipments) {
        ArrayList<Shipment> booked = new ArrayList<>();

        boolean another;
        do {
            System.out.println("\n--- New Shipment ---");
            Shipment s = bookOneShipment(sc, shipments);
            if (s != null) {
                booked.add(s);
                myShipments.add(s);
            }
            another = TransportationManagementSystem.readYesNo(sc, "\nDo you want to ship another shipment? (yes/no): ");
        } while (another);

        if (booked.isEmpty()) {
            System.out.println("\nNo shipments were booked.");
            return;
        }

        System.out.println("\n===== Your Shipment Details =====");
        for (Shipment s : booked) {
            System.out.println(s.getDetails());
            System.out.println("---------------------------------");
        }
    }

    private Shipment bookOneShipment(Scanner sc, ArrayList<Shipment> shipments) {
        String from;
        String to;

        // choose cities until we get a route the system supports
        while (true) {
            from = chooseCity(sc, "Ship FROM which city?");
            to = chooseCity(sc, "Ship TO which city?");

            if (from.equals(to)) {
                System.out.println("Origin and destination cannot be the same city. Please choose again.");
            } else if (booking.calculateDistance(from, to) <= 0) {
                System.out.println("Sorry, there is no available route between " + from + " and " + to
                        + ". Please choose again.");
            } else {
                break;
            }
        }

        System.out.println("\nWhat are you shipping?");
        for (int i = 1; i <= 5; i++) {
            System.out.println(i + ". " + booking.getCargoName(i));
        }
        int cargoType = TransportationManagementSystem.readInt(sc, "Choose cargo type: ", 1, 5);

        int quantity = TransportationManagementSystem.readInt(sc, "Number of items: ", 1, 100000);

        String deliveryDate = readDeliveryDate(sc);

        return booking.createBooking(shipments, from, to, cargoType, quantity, deliveryDate);
    }

    private String chooseCity(Scanner sc, String title) {
        System.out.println("\n" + title);
        for (int i = 1; i <= 4; i++) {
            System.out.println(i + ". " + booking.getCityName(i));
        }
        int number = TransportationManagementSystem.readInt(sc, "Choose city: ", 1, 4);
        return booking.getCityName(number);
    }

    private String readDeliveryDate(Scanner sc) {
        while (true) {
            String text = TransportationManagementSystem.readNonEmpty(sc, "Delivery date (yyyy-MM-dd): ");
            try {
                LocalDate date = LocalDate.parse(text);
                if (date.isBefore(LocalDate.now())) {
                    System.out.println("Delivery date cannot be in the past.");
                } else {
                    return date.toString();
                }
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Example: 2026-12-25");
            }
        }
    }

    // ------------------------------------------------------- View My Shipments

    /** Shows every shipment this customer has booked, with its current status. */
    public void viewMyShipments() {
        if (myShipments.isEmpty()) {
            System.out.println("\nYou have no shipments yet.");
            return;
        }

        System.out.println("\n===== My Shipments (" + myShipments.size() + ") =====");
        for (Shipment s : myShipments) {
            System.out.println(s.getDetails());
            System.out.println("---------------------------------");
        }
    }

    // ---------------------------------------------------------- Track Shipment

    /** Shows the current status for a tracking number; Enter refreshes it. */
    public void trackShipment(Scanner sc, ArrayList<Shipment> shipments) {
        String trackingNumber = TransportationManagementSystem.readNonEmpty(sc, "\nEnter tracking number: ");

        if (tracker.track(shipments, trackingNumber) == null) {
            System.out.println("Invalid tracking number. No shipment found.");
            return;
        }

        while (true) {
            ShipmentStatus status = tracker.track(shipments, trackingNumber);   // asks again every refresh

            System.out.println("\nTracking No : " + trackingNumber.trim());
            System.out.println("Status      : " + status);

            System.out.print("\nPress Enter to refresh the status, or type 0 to go back: ");
            if (sc.nextLine().trim().equals("0")) return;
        }
    }
}