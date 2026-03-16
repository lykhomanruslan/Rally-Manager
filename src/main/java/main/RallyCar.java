package main;

/**
 * Abstract base class for all rally cars.
 */
public abstract class RallyCar {

    private String make;
    private String model;
    private int horsepower;

    /**
     * Creates a rally car.
     *
     * @param make       car manufacturer
     * @param model      car model
     * @param horsepower engine horsepower
     */
    public RallyCar(String make, String model, int horsepower) {
        this.make = make;
        this.model = model;
        this.horsepower = horsepower;
    }

    /**
     * Returns the car make.
     *
     * @return make
     */
    public String getMake() {
        return make;
    }

    /**
     * Returns the car model.
     *
     * @return model
     */
    public String getModel() {
        return model;
    }

    /**
     * Returns the car horsepower.
     *
     * @return horsepower
     */
    public int getHorsepower() {
        return horsepower;
    }

    /**
     * Calculates the performance rating of the car.
     *
     * @return performance value
     */
    public abstract double calculatePerformance();
}