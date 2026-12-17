package rental;

/** One rental of one vehicle by one customer. */
public class Rental {

    /** static: shared by all rentals, so every new rental gets the next ID. */
    private static int nextId = 1001;

    private final int rentalId;
    private final Vehicle vehicle;
    private final Customer customer;
    private final int days;
    private final boolean withDriver;
    private boolean returned;

    public Rental(Vehicle vehicle, Customer customer, int days, boolean withDriver) {
        if (days <= 0) {
            throw new IllegalArgumentException("Days must be at least 1");
        }
        this.rentalId = nextId++;
        this.vehicle = vehicle;
        this.customer = customer;
        this.days = days;
        this.withDriver = withDriver;
    }

    public double getRentAmount() {
        // Dynamic dispatch: the right calculateRent runs for Car, Bike or Truck.
        return vehicle.calculateRent(days, withDriver);
    }

    public double getInsuranceAmount() {
        if (vehicle instanceof Insurable insurable) {
            return insurable.getInsuranceCost() * days;
        }
        return 0;
    }

    public double getTotal() {
        return getRentAmount() + getInsuranceAmount();
    }

    public String getBill() {
        StringBuilder sb = new StringBuilder();
        String line = "-".repeat(44) + "\n";
        sb.append(line);
        sb.append(String.format("  BILL  #%d%s%n", rentalId, returned ? "  (returned)" : ""));
        sb.append(line);
        sb.append(String.format("  Customer : %s%n", customer));
        sb.append(String.format("  Vehicle  : %s %s (%s)%n", vehicle.getType(), vehicle.getModel(), vehicle.getId()));
        sb.append(String.format("  Days     : %d   Driver: %s%n", days, withDriver ? "Yes" : "No"));
        sb.append(line);
        double base = vehicle.getPricePerDay() * days;
        double adjustment = vehicle.calculateRent(days) - base;
        sb.append(String.format("  %-26s Rs %10.2f%n",
                String.format("Base (%d x %.0f)", days, vehicle.getPricePerDay()), base));
        if (adjustment != 0) {
            String label = adjustment > 0 ? vehicle.getType() + " extra charge" : vehicle.getType() + " discount";
            sb.append(String.format("  %-26s Rs %10.2f%n", label, adjustment));
        }
        if (withDriver) {
            sb.append(String.format("  %-26s Rs %10.2f%n", "Driver", Vehicle.DRIVER_CHARGE_PER_DAY * days));
        }
        if (vehicle instanceof Insurable) {
            sb.append(String.format("  %-26s Rs %10.2f%n", "Insurance", getInsuranceAmount()));
        }
        sb.append(line);
        sb.append(String.format("  %-26s Rs %10.2f%n", "TOTAL", getTotal()));
        sb.append(line);
        return sb.toString();
    }

    public int getRentalId() {
        return rentalId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public Customer getCustomer() {
        return customer;
    }

    public int getDays() {
        return days;
    }

    public boolean isReturned() {
        return returned;
    }

    void markReturned() {
        this.returned = true;
    }
}
