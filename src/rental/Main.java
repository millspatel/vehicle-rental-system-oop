package rental;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner in = new Scanner(System.in);
    private static final RentalShop shop = new RentalShop("City Wheels Rentals");

    public static void main(String[] args) {
        loadVehicles();
        System.out.println("=== " + shop.getName() + " ===");

        while (true) {
            System.out.println();
            System.out.println("1. Show available vehicles");
            System.out.println("2. Rent a vehicle");
            System.out.println("3. Return a vehicle");
            System.out.println("4. Show bill");
            System.out.println("5. Show all rentals");
            System.out.println("0. Exit");
            String choice = prompt("Choose");
            if (choice == null) {
                return; // input closed
            }
            try {
                switch (choice) {
                    case "1" -> showAvailable();
                    case "2" -> rent();
                    case "3" -> returnVehicle();
                    case "4" -> showBill();
                    case "5" -> showRentals();
                    case "0" -> {
                        System.out.println("Goodbye!");
                        return;
                    }
                    default -> System.out.println("Please choose 0-5.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void loadVehicles() {
        shop.addVehicle(new Car("C1", "Maruti Swift", 1800, 5));
        shop.addVehicle(new Car("C2", "Toyota Innova", 3200, 7));
        shop.addVehicle(new Bike("B1", "Honda Activa", 400, false));
        shop.addVehicle(new Bike("B2", "Royal Enfield Classic", 900, true));
        shop.addVehicle(new Truck("T1", "Tata Ace", 2500, 1.0));
        shop.addVehicle(new Truck("T2", "Ashok Leyland Dost", 3500, 2.5));
    }

    private static void showAvailable() {
        List<Vehicle> available = shop.getAvailableVehicles();
        if (available.isEmpty()) {
            System.out.println("No vehicles available right now.");
            return;
        }
        System.out.println("Available vehicles:");
        for (Vehicle v : available) {
            System.out.println("  " + v);
        }
    }

    private static void rent() {
        showAvailable();
        String vehicleId = prompt("Vehicle id");
        String name = prompt("Your name");
        String phone = prompt("Phone (10 digits)");
        int days = readInt("Number of days");
        boolean withDriver = prompt("Need a driver? (y/n)").trim().equalsIgnoreCase("y");

        Rental rental = shop.rentVehicle(vehicleId, new Customer(name, phone), days, withDriver);
        System.out.println("Rented! Your rental id is " + rental.getRentalId());
        System.out.print(rental.getBill());
    }

    private static void returnVehicle() {
        int rentalId = readInt("Rental id");
        Rental rental = shop.returnVehicle(rentalId);
        System.out.println(rental.getVehicle().getModel() + " returned. Final bill:");
        System.out.print(rental.getBill());
    }

    private static void showBill() {
        int rentalId = readInt("Rental id");
        Rental rental = shop.findRental(rentalId);
        if (rental == null) {
            System.out.println("No rental with id " + rentalId);
            return;
        }
        System.out.print(rental.getBill());
    }

    private static void showRentals() {
        if (shop.getRentals().isEmpty()) {
            System.out.println("No rentals yet.");
            return;
        }
        for (Rental r : shop.getRentals()) {
            System.out.printf("  #%d  %-22s %-20s %2d days  Rs %10.2f  %s%n",
                    r.getRentalId(), r.getVehicle().getModel(), r.getCustomer().getName(),
                    r.getDays(), r.getTotal(), r.isReturned() ? "Returned" : "Active");
        }
    }

    private static String prompt(String label) {
        System.out.print(label + ": ");
        if (!in.hasNextLine()) {
            return null;
        }
        return in.nextLine().trim();
    }

    private static int readInt(String label) {
        String text = prompt(label);
        if (text == null) {
            throw new IllegalStateException("No input");
        }
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("'" + text + "' is not a number");
        }
    }
}
