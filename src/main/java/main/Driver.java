package main;

/**
 * Represents one rally driver in the championship.
 */
public class Driver {

    private String name;
    private String country;
    private int points;
    private RallyCar car;

    /**
     * Creates a new driver.
     *
     * @param name    driver's name
     * @param country driver's country
     * @param car     driver's current rally car
     */
    public Driver(String name, String country, RallyCar car) {
        this.name = name;
        this.country = country;
        this.car = car;
        this.points = 0;
    }

    /**
     * Returns the driver's name.
     *
     * @return driver name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the driver's name.
     *
     * @param name new driver name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the driver's country.
     *
     * @return driver country
     */
    public String getCountry() {
        return country;
    }

    /**
     * Sets the driver's country.
     *
     * @param country new driver country
     */
    public void setCountry(String country) {
        this.country = country;
    }

    /**
     * Returns the driver's total championship points.
     *
     * @return total points
     */
    public int getPoints() {
        return points;
    }

    /**
     * Returns the driver's current car.
     *
     * @return rally car
     */
    public RallyCar getCar() {
        return car;
    }

    /**
     * Changes the driver's car.
     *
     * @param car new rally car
     */
    public void setCar(RallyCar car) {
        if (car == null) {
            throw new IllegalArgumentException("Car cannot be null.");
        }
        this.car = car;
    }

    /**
     * Adds championship points to the driver.
     *
     * @param points points to add
     */
    public void addPoints(int points) {
        if (points < 0) {
            throw new IllegalArgumentException("Points cannot be negative.");
        }
        this.points += points;
    }
}