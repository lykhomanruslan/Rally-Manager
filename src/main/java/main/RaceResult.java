package main;

import java.util.List;

/**
 * Abstraction for recording and retrieving race results.
 */
public interface RaceResult {

    /**
     * Records the result of one driver in a race.
     *
     * @param driver   driver who participated
     * @param position finishing position
     * @param points   points earned
     */
    void recordResult(Driver driver, int position, int points);

    /**
     * Returns the number of points a driver earned in this race.
     *
     * @param driver driver whose points are requested
     * @return race points for the driver
     */
    int getDriverPoints(Driver driver);

    /**
     * Returns the ordered list of drivers in the race result.
     *
     * @return race result list
     */
    List<Driver> getResults();
}