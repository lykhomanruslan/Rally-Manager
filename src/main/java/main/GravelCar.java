package main;

/**
 * Rally car optimized for gravel surfaces.
 */
public class GravelCar extends RallyCar {

    private double suspensionTravel;

    /**
     * Creates a gravel car.
     *
     * @param make              car manufacturer
     * @param model             car model
     * @param horsepower        engine horsepower
     * @param suspensionTravel  suspension travel in suitable units
     */
    public GravelCar(String make, String model, int horsepower, double suspensionTravel) {
        super(make, model, horsepower);
        this.suspensionTravel = suspensionTravel;
    }

    /**
     * Returns the suspension travel.
     *
     * @return suspension travel
     */
    public double getSuspensionTravel() {
        return suspensionTravel;
    }

    /**
     * Calculates performance for gravel conditions.
     *
     * @return gravel performance rating
     */
    @Override
    public double calculatePerformance() {
        return getHorsepower() * 0.75 + suspensionTravel * 1.5;
    }
}