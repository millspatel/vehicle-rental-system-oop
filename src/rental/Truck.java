package rental;

/** A truck pays a heavy-vehicle surcharge on every day and must be insured. */
public class Truck extends Vehicle implements Insurable {

    public static final double HEAVY_VEHICLE_SURCHARGE = 0.25;

    private final double loadCapacityTons;

    public Truck(String id, String model, double pricePerDay, double loadCapacityTons) {
        super(id, model, pricePerDay);
        if (loadCapacityTons <= 0) {
            throw new IllegalArgumentException("Load capacity must be positive");
        }
        this.loadCapacityTons = loadCapacityTons;
    }

    @Override
    public double calculateRent(int days) {
        checkDays(days);
        double dailyRate = getPricePerDay() * (1 + HEAVY_VEHICLE_SURCHARGE);
        return dailyRate * days;
    }

    @Override
    public double getInsuranceCost() {
        return 100 + 50 * loadCapacityTons;
    }

    @Override
    public String getType() {
        return "Truck";
    }

    public double getLoadCapacityTons() {
        return loadCapacityTons;
    }
}
