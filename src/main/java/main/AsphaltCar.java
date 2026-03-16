package main;

/**
 * Rally car optimized for asphalt surfaces.
 */
public class AsphaltCar extends RallyCar {

    private double downforce;

    /**
     * Creates an asphalt car.
     *
     * @param make        car manufacturer
     * @param model       car model
     * @param horsepower  engine horsepower
     * @param downforce   aerodynamic downforce value
     */
    public AsphaltCar(String make, String model, int horsepower, double downforce) {
        super(make, model, horsepower);
        this.downforce = downforce;
    }

    /**
     * Returns the downforce.
     *
     * @return downforce value
     */
    public double getDownforce() {
        return downforce;
    }

    /**
     * Calculates performance for asphalt conditions.
     *
     * @return asphalt performance rating
     */
    @Override
    public double calculatePerformance() {
        return getHorsepower() * 0.85 + downforce * 2.0;
    }
}