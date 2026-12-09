package transportationmanagementsystem;

import java.util.ArrayList;
import java.util.Scanner;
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
 * Employee main class.
 * Functions: View All Shipments, View Shipment Details, Update Shipment Status.
 */
public class Employee {

    private static int nextId = 1;

    private final int employeeId;
    private final String name;
    private final ViewShipmentDetails viewer = new ViewShipmentDetails();      // View Shipment Details logic (teammate 2)
    private final UpdateShipmentStatus updater = new UpdateShipmentStatus();   // Update Shipment Status logic (teammate 4)

    public Employee(String name) {
        this.employeeId = nextId++;
        this.name = name;
    }

    public int getEmployeeId() { return employeeId; }

    public String getName() { return name; }

    // ------------------------------------------------------------------ menu

    public void start(Scanner sc, ArrayList<Shipment> shipments) {
        while (true) {
            System.out.println("\n===== Employee Menu (" + name + ") =====");
            System.out.println("1. View All Shipments");
            System.out.println("2. View Shipment Details");
            System.out.println("3. Update Shipment Status");
            System.out.println("0. Back");
            int choice = TransportationManagementSystem.readInt(sc, "Choose: ", 0, 3);

            if (choice == 1) viewAllShipments(shipments);
            else if (choice == 2) viewShipmentDetails(sc, shipments);
            else if (choice == 3) updateShipmentStatus(sc, shipments);
            else return;
        }
    }

    // ------------------------------------------------------ View All Shipments

    /** Lists every shipment in the system with its current status. Returns false if there are none. */
    public boolean viewAllShipments(ArrayList<Shipment> shipments) {
        if (shipments.isEmpty()) {
            System.out.println("\nThere are no shipments yet.");
            return false;
        }

        System.out.println("\n===== All Shipments (" + shipments.size() + ") =====");
        for (Shipment s : shipments) {
            System.out.println(s.getTrackingNumber() + "  |  " + s.getFromCity() + " -> "
                    + s.getToCity() + "  |  " + s.getStatus());
        }
        return true;
    }

    // ---------------------------------------------------- View Shipment Details

    public void viewShipmentDetails(Scanner sc, ArrayList<Shipment> shipments) {
        if (!viewAllShipments(shipments)) return;

        String trackingNumber = TransportationManagementSystem.readNonEmpty(sc, "\nEnter tracking number: ");
        String details = viewer.getDetails(shipments, trackingNumber);

        if (details == null) {
            System.out.println("Shipment not found. Please check the tracking number.");
            return;
        }

        System.out.println("\n===== Shipment Details =====");
        System.out.println(details);
    }

    // --------------------------------------------------- Update Shipment Status

    public void updateShipmentStatus(Scanner sc, ArrayList<Shipment> shipments) {
        if (!viewAllShipments(shipments)) return;

        String trackingNumber = TransportationManagementSystem.readNonEmpty(sc, "\nEnter tracking number: ");
        String details = viewer.getDetails(shipments, trackingNumber);

        if (details == null) {
            System.out.println("Shipment not found. Please check the tracking number.");
            return;
        }

        System.out.println("\n===== Shipment Details =====");
        System.out.println(details);

        ShipmentStatus[] statuses = ShipmentStatus.values();
        System.out.println("\nSelect the new status:");
        for (int i = 0; i < statuses.length; i++) {
            System.out.println((i + 1) + ". " + statuses[i]);
        }
        int choice = TransportationManagementSystem.readInt(sc, "Choose: ", 1, statuses.length);
        ShipmentStatus newStatus = statuses[choice - 1];

        if (updater.update(shipments, trackingNumber, newStatus)) {
            System.out.println("Status updated successfully to " + newStatus + ".");
        } else {
            System.out.println("Status was not updated. The shipment may already be " + newStatus + ".");
        }
    }
}