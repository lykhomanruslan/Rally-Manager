package main;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Singleton class that manages drivers and race results in the championship.
 */
public class ChampionshipManager {

    private static ChampionshipManager instance;

    private final List<Driver> drivers;
    private final List<RallyRaceResult> races;

    private static int totalDrivers;
    private static int totalRaces;

    /**
     * Private constructor for Singleton pattern.
     */
    private ChampionshipManager() {
        this.drivers = new ArrayList<>();
        this.races = new ArrayList<>();
    }

    /**
     * Returns the single instance of ChampionshipManager.
     *
     * @return singleton instance
     */
    public static ChampionshipManager getInstance() {
        if (instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    /**
     * Registers a driver into the championship.
     *
     * @param driver driver to register
     */
    public void registerDriver(Driver driver) {
        if (driver == null) {
            throw new IllegalArgumentException("Driver cannot be null.");
        }

        if (!drivers.contains(driver)) {
            drivers.add(driver);
            totalDrivers++;
        }
    }

    /**
     * Adds a race result to the championship.
     *
     * @param result race result to add
     */
    public void addRaceResult(RallyRaceResult result) {
        if (result == null) {
            throw new IllegalArgumentException("Race result cannot be null.");
        }

        races.add(result);
        totalRaces++;
    }

    /**
     * Returns driver standings sorted by points in descending order.
     *
     * @return sorted list of drivers
     */
    public List<Driver> getDriverStandings() {
        List<Driver> standings = new ArrayList<>(drivers);
        standings.sort(
                Comparator.comparingInt(Driver::getPoints)
                        .reversed()
                        .thenComparing(Driver::getName)
        );
        return standings;
    }

    /**
     * Returns the current leading driver.
     *
     * @return leading driver, or null if no drivers exist
     */
    public static Driver getLeadingDriver() {
        List<Driver> standings = getInstance().getDriverStandings();
        return standings.isEmpty() ? null : standings.get(0);
    }

    /**
     * Calculates the total championship points of all registered drivers.
     *
     * @return total championship points
     */
    public static int getTotalChampionshipPoints() {
        int totalPoints = 0;

        for (Driver driver : getInstance().drivers) {
            totalPoints += driver.getPoints();
        }

        return totalPoints;
    }

    /**
     * Returns the total number of registered drivers.
     *
     * @return total drivers
     */
    public static int getTotalDriversRegistered() {
        return totalDrivers;
    }

    /**
     * Returns the total number of races held.
     *
     * @return total races
     */
    public static int getTotalRacesRecorded() {
        return totalRaces;
    }
}