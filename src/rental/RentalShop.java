package rental;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RentalShop {

    private final String name;
    // One list typed as Vehicle holds a mix of Car, Bike and Truck objects.
    private final List<Vehicle> vehicles = new ArrayList<>();
    private final List<Rental> rentals = new ArrayList<>();

    public RentalShop(String name) {
        this.name = name;
    }

    public void addVehicle(Vehicle vehicle) {
        if (findVehicle(vehicle.getId()) != null) {
            throw new IllegalArgumentException("Vehicle id already exists: " + vehicle.getId());
        }
        vehicles.add(vehicle);
    }

    public List<Vehicle> getAvailableVehicles() {
        List<Vehicle> available = new ArrayList<>();
        for (Vehicle v : vehicles) {
            if (v.isAvailable()) {
                available.add(v);
            }
        }
        return available;
    }

    public List<Vehicle> getAllVehicles() {
        return Collections.unmodifiableList(vehicles);
    }

    public Vehicle findVehicle(String id) {
        for (Vehicle v : vehicles) {
            if (v.getId().equalsIgnoreCase(id)) {
                return v;
            }
        }
        return null;
    }

    public Rental rentVehicle(String vehicleId, Customer customer, int days, boolean withDriver) {
        Vehicle vehicle = findVehicle(vehicleId);
        if (vehicle == null) {
            throw new IllegalArgumentException("No vehicle with id " + vehicleId);
        }
        if (!vehicle.isAvailable()) {
            throw new IllegalStateException(vehicle.getModel() + " is already rented");
        }
        Rental rental = new Rental(vehicle, customer, days, withDriver);
        vehicle.setAvailable(false);
        rentals.add(rental);
        return rental;
    }

    public Rental returnVehicle(int rentalId) {
        Rental rental = findRental(rentalId);
        if (rental == null) {
            throw new IllegalArgumentException("No rental with id " + rentalId);
        }
        if (rental.isReturned()) {
            throw new IllegalStateException("Rental " + rentalId + " was already returned");
        }
        rental.markReturned();
        rental.getVehicle().setAvailable(true);
        return rental;
    }

    public Rental findRental(int rentalId) {
        for (Rental r : rentals) {
            if (r.getRentalId() == rentalId) {
                return r;
            }
        }
        return null;
    }

    public List<Rental> getRentals() {
        return Collections.unmodifiableList(rentals);
    }

    public String getName() {
        return name;
    }
}
