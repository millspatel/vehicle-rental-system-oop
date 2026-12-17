package rental;

/** A car adds a fixed AC charge to every rental and must be insured. */
public class Car extends Vehicle implements Insurable {

    public static final double AC_CHARGE = 500;

    private final int seats;

    public Car(String id, String model, double pricePerDay, int seats) {
        super(id, model, pricePerDay); // constructor chaining with super(...)
        if (seats <= 0) {
            throw new IllegalArgumentException("Seats must be positive");
        }
        this.seats = seats;
    }

    @Override
    public double calculateRent(int days) {
        checkDays(days);
        return getPricePerDay() * days + AC_CHARGE;
    }

    @Override
    public double getInsuranceCost() {
        return 150;
    }

    @Override
    public String getType() {
        return "Car";
    }

    public int getSeats() {
        return seats;
    }
}
