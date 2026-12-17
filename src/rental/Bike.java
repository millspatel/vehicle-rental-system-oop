package rental;

/** A bike gets a discount on long rentals. Bikes are not Insurable. */
public class Bike extends Vehicle {

    public static final int LONG_RENTAL_DAYS = 7;
    public static final double LONG_RENTAL_DISCOUNT = 0.15;

    private final boolean geared;

    public Bike(String id, String model, double pricePerDay, boolean geared) {
        super(id, model, pricePerDay);
        this.geared = geared;
    }

    @Override
    public double calculateRent(int days) {
        checkDays(days);
        double rent = getPricePerDay() * days;
        if (days >= LONG_RENTAL_DAYS) {
            rent -= rent * LONG_RENTAL_DISCOUNT;
        }
        return rent;
    }

    @Override
    public String getType() {
        return "Bike";
    }

    public boolean isGeared() {
        return geared;
    }
}
