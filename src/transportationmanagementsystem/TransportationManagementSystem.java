/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package transportationmanagementsystem;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author joalg
 */
public class TransportationManagementSystem {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
                Scanner sc = new Scanner(System.in);
        ArrayList<Shipment> shipments = new ArrayList<>();   
        ArrayList<Customer> customers = new ArrayList<>();   

        System.out.println("===== Transportation Management System =====");

        while (true) {
            System.out.println("\nLogin as:");
            System.out.println("1. Customer");
            System.out.println("2. Employee");
            System.out.println("0. Exit");
            int choice = readInt(sc, "Choose: ", 0, 2);

            if (choice == 1) {
                String name = readNonEmpty(sc, "Enter your name: ");
                findOrCreateCustomer(customers, name).start(sc, shipments);
            } else if (choice == 2) {
                String name = readNonEmpty(sc, "Enter your name: ");
                new Employee(name).start(sc, shipments);
            } else {
                System.out.println("Goodbye!");
                break;
            }
        }
        sc.close();
    }

    private static Customer findOrCreateCustomer(ArrayList<Customer> customers, String name) {
        for (Customer c : customers) {
            if (c.getName().equalsIgnoreCase(name)) return c;
        }
        Customer created = new Customer(name);
        customers.add(created);
        return created;
    }

    // -----------------------------------

    public static int readInt(Scanner sc, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) return value;
            } catch (NumberFormatException e) {
            }
            System.out.println("Invalid input. Please enter a number between " + min + " and " + max + ".");
        }
    }

    public static boolean readYesNo(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim().toLowerCase();
            if (line.equals("yes") || line.equals("y")) return true;
            if (line.equals("no") || line.equals("n")) return false;
            System.out.println("Please answer yes or no.");
        }
    }

    public static String readNonEmpty(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            if (!line.isEmpty()) return line;
            System.out.println("This field cannot be empty.");
        }
    }
    
}
