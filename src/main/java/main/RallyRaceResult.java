package main;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Stores the result of one rally race.
 */
public class RallyRaceResult implements RaceResult {

    private String raceName;
    private String location;
    private Map<Driver, Integer> results;
    private Map<Driver, Integer> positions;

    /**
     * Creates a race result object.
     *
     * @param raceName name of the race
     * @param location race location
     */
    public RallyRaceResult(String raceName, String location) {
        this.raceName = raceName;
        this.location = location;
        this.results = new HashMap<>();
        this.positions = new HashMap<>();
    }

    /**
     * Returns the race name.
     *
     * @return race name
     */
    public String getRaceName() {
        return raceName;
    }

    /**
     * Returns the location.
     *
     * @return race location
     */
    public String getLocation() {
        return location;
    }

    /**
     * Records the result for one driver and updates the driver's total points.
     *
     * @param driver   driver in the race
     * @param position finishing position
     * @param points   earned points
     */
    @Override
    public void recordResult(Driver driver, int position, int points) {
        if (driver == null) {
            throw new IllegalArgumentException("Driver cannot be null.");
        }
        if (position <= 0) {
            throw new IllegalArgumentException("Position must be positive.");
        }
        if (points < 0) {
            throw new IllegalArgumentException("Points cannot be negative.");
        }

        results.put(driver, points);
        positions.put(driver, position);
        driver.addPoints(points);
    }

    /**
     * Returns the points earned by a driver in this race.
     *
     * @param driver driver whose points are requested
     * @return points from this race, or 0 if not found
     */
    @Override
    public int getDriverPoints(Driver driver) {
        Integer value = results.get(driver);
        return value == null ? 0 : value;
    }

    /**
     * Returns race participants ordered by finishing position.
     *
     * @return ordered list of drivers
     */
    @Override
    public List<Driver> getResults() {
        List<Driver> orderedDrivers = new ArrayList<>(positions.keySet());
        orderedDrivers.sort((d1, d2) -> Integer.compare(positions.get(d1), positions.get(d2)));
        return orderedDrivers;
    }
}
