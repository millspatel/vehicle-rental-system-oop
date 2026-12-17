package rental;

/**
 * Interface: only some vehicles need insurance. Car and Truck implement it,
 * Bike does not.
 */
public interface Insurable {

    /** Insurance cost for one day of rental. */
    double getInsuranceCost();
}
