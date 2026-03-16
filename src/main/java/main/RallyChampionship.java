package main;

import java.util.List;

/**
 * Main class for demonstrating the Rally Championship Management System.
 */
public class RallyChampionship {

    /**
     * Entry point of the program.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        ChampionshipManager manager = ChampionshipManager.getInstance();

        // Cars for gravel race
        GravelCar ogierGravelCar = new GravelCar("Toyota", "GR Yaris Rally1", 500, 32.0);
        GravelCar rovanperaGravelCar = new GravelCar("Toyota", "GR Yaris Rally1", 500, 31.5);
        GravelCar tanakGravelCar = new GravelCar("Hyundai", "i20 N Rally1", 495, 30.0);
        GravelCar neuvilleGravelCar = new GravelCar("Hyundai", "i20 N Rally1", 495, 29.5);

        // Drivers
        Driver ogier = new Driver("Sébastien Ogier", "France", ogierGravelCar);
        Driver rovanpera = new Driver("Kalle Rovanperä", "Finland", rovanperaGravelCar);
        Driver tanak = new Driver("Ott Tänak", "Estonia", tanakGravelCar);
        Driver neuville = new Driver("Thierry Neuville", "Belgium", neuvilleGravelCar);

        manager.registerDriver(ogier);
        manager.registerDriver(rovanpera);
        manager.registerDriver(tanak);
        manager.registerDriver(neuville);

        // Race 1: Gravel
        RallyRaceResult rallyFinland = new RallyRaceResult("Rally Finland", "Jyväskylä");
        rallyFinland.recordResult(ogier, 1, 25);
        rallyFinland.recordResult(tanak, 2, 18);
        rallyFinland.recordResult(rovanpera, 3, 15);
        rallyFinland.recordResult(neuville, 4, 12);
        manager.addRaceResult(rallyFinland);

        // Demonstrate car switching before race 2
        AsphaltCar ogierAsphaltCar = new AsphaltCar("Toyota", "GR Yaris Rally1", 500, 24.0);
        AsphaltCar rovanperaAsphaltCar = new AsphaltCar("Toyota", "GR Yaris Rally1", 500, 23.5);
        AsphaltCar tanakAsphaltCar = new AsphaltCar("Hyundai", "i20 N Rally1", 495, 22.0);
        AsphaltCar neuvilleAsphaltCar = new AsphaltCar("Hyundai", "i20 N Rally1", 495, 25.0);

        ogier.setCar(ogierAsphaltCar);
        rovanpera.setCar(rovanperaAsphaltCar);
        tanak.setCar(tanakAsphaltCar);
        neuville.setCar(neuvilleAsphaltCar);

        // Race 2: Asphalt
        RallyRaceResult monteCarlo = new RallyRaceResult("Monte Carlo Rally", "Monaco");
        monteCarlo.recordResult(rovanpera, 1, 25);
        monteCarlo.recordResult(neuville, 2, 18);
        monteCarlo.recordResult(ogier, 3, 15);
        monteCarlo.recordResult(tanak, 4, 12);
        manager.addRaceResult(monteCarlo);

        printStandings(manager);
        printLeader();
        printStatistics(manager);
        printRaceResults(rallyFinland, monteCarlo);
        printPerformanceRatings(ogierGravelCar, ogierAsphaltCar);
    }

    /**
     * Prints championship standings in descending order of points.
     *
     * @param manager championship manager singleton
     */
    private static void printStandings(ChampionshipManager manager) {
        List<Driver> standings = manager.getDriverStandings();

        for (int i = 0; i < standings.size(); i++) {
            Driver driver = standings.get(i);
            System.out.println((i + 1) + ". " + driver.getName()
                    + " (" + driver.getCountry() + "): "
                    + driver.getPoints() + " points");
        }
    }

    /**
     * Prints the current championship leader.
     */
    private static void printLeader() {
        Driver leader = ChampionshipManager.getLeadingDriver();

        System.out.println("===== CHAMPIONSHIP LEADER =====");
        if (leader != null) {
            System.out.println(leader.getName() + " with " + leader.getPoints() + " points");
        } else {
            System.out.println("No leader available.");
        }
    }

    /**
     * Prints championship statistics.
     *
     * @param manager championship manager singleton
     */
    private static void printStatistics(ChampionshipManager manager) {
        List<Driver> standings = manager.getDriverStandings();

        System.out.println("===== CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total Drivers: " + ChampionshipManager.getTotalDriversRegistered());
        System.out.println("Total Races: " + ChampionshipStatistics.getTotalRacesHeld());
        System.out.printf("Average Points Per Driver: %.2f%n",
                ChampionshipStatistics.calculateAveragePointsPerDriver(standings));
        System.out.println("Most Successful Country: "
                + ChampionshipStatistics.findMostSuccessfulCountry(standings));
        System.out.println("Total Championship Points: "
                + ChampionshipManager.getTotalChampionshipPoints());
    }

    /**
     * Prints detailed race results.
     *
     * @param races race results to print
     */
    private static void printRaceResults(RallyRaceResult... races) {
        System.out.println("===== RACE RESULTS =====");

        for (RallyRaceResult race : races) {
            System.out.println("Race: " + race.getRaceName() + " (" + race.getLocation() + ")");

            List<Driver> results = race.getResults();
            for (int i = 0; i < results.size(); i++) {
                Driver driver = results.get(i);
                System.out.println(" Position " + (i + 1) + ": "
                        + driver.getName() + " - "
                        + race.getDriverPoints(driver) + " points");
            }
        }
    }

    /**
     * Prints performance ratings for one gravel and one asphalt car.
     *
     * @param gravelCar  gravel car example
     * @param asphaltCar asphalt car example
     */
    private static void printPerformanceRatings(GravelCar gravelCar, AsphaltCar asphaltCar) {
        System.out.println("===== CAR PERFORMANCE RATINGS =====");
        System.out.printf("Gravel Car Performance: %.1f%n", gravelCar.calculatePerformance());
        System.out.printf("Asphalt Car Performance: %.1f%n", asphaltCar.calculatePerformance());
    }
}