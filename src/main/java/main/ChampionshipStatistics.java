package main;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Utility class containing static methods for championship statistics.
 */
public final class ChampionshipStatistics {

    /**
     * Private constructor to prevent instantiation.
     */
    private ChampionshipStatistics() {
    }

    /**
     * Calculates the average points per driver.
     *
     * @param drivers list of drivers
     * @return average points per driver
     */
    public static double calculateAveragePointsPerDriver(List<Driver> drivers) {
        if (drivers == null || drivers.isEmpty()) {
            return 0.0;
        }

        int totalPoints = 0;
        for (Driver driver : drivers) {
            totalPoints += driver.getPoints();
        }

        return (double) totalPoints / drivers.size();
    }

    /**
     * Finds the country with the highest total amount of driver points.
     *
     * @param drivers list of drivers
     * @return most successful country
     */
    public static String findMostSuccessfulCountry(List<Driver> drivers) {
        if (drivers == null || drivers.isEmpty()) {
            return "No data";
        }

        Map<String, Integer> countryPoints = new HashMap<>();

        for (Driver driver : drivers) {
            String country = driver.getCountry();
            int updatedPoints = countryPoints.getOrDefault(country, 0) + driver.getPoints();
            countryPoints.put(country, updatedPoints);
        }

        String bestCountry = null;
        int maxPoints = -1;

        for (Map.Entry<String, Integer> entry : countryPoints.entrySet()) {
            if (entry.getValue() > maxPoints) {
                maxPoints = entry.getValue();
                bestCountry = entry.getKey();
            }
        }

        return bestCountry;
    }

    /**
     * Returns the total number of races held in the championship.
     *
     * @return total races held
     */
    public static int getTotalRacesHeld() {
        return ChampionshipManager.getTotalRacesRecorded();
    }
}