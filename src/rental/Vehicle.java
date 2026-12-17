package rental;

/**
 * Abstraction: every vehicle in the shop is a Vehicle, but you can never rent
 * a plain "Vehicle". Each subclass must decide how its rent is calculated.
 */
public abstract class Vehicle {

    /** Extra charge per day when the customer asks for a driver. */
    public static final double DRIVER_CHARGE_PER_DAY = 600;

    // Encapsulation: fields are private and changed only through checked setters.
    private final String id;
    private final String model;
    private double pricePerDay;
    private boolean isAvailable;

    protected Vehicle(String id, String model, double pricePerDay) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Vehicle id cannot be empty");
        }
        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("Vehicle model cannot be empty");
        }
        this.id = id;
        this.model = model;
        this.pricePerDay = checkPrice(pricePerDay);
        this.isAvailable = true;
    }

    /** Polymorphism (overriding): Car, Bike and Truck each calculate rent their own way. */
    public abstract double calculateRent(int days);

    /** Polymorphism (overloading): same name, extra parameter for a driver. */
    public double calculateRent(int days, boolean withDriver) {
        double rent = calculateRent(days);
        if (withDriver) {
            rent += DRIVER_CHARGE_PER_DAY * days;
        }
        return rent;
    }

    public abstract String getType();

    protected static void checkDays(int days) {
        if (days <= 0) {
            throw new IllegalArgumentException("Days must be at least 1");
        }
    }

    public String getId() {
        return id;
    }

    public String getModel() {
        return model;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    public void setPricePerDay(double pricePerDay) {
        this.pricePerDay = checkPrice(pricePerDay);
    }

    private static double checkPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price per day cannot be negative");
        }
        return price;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }

    @Override
    public String toString() {
        return String.format("%-5s %-6s %-22s Rs %8.2f/day  %s",
                id, getType(), model, pricePerDay, isAvailable ? "Available" : "Rented");
    }
}
