import java.util.List;

public class RallyChampionship {

    public static void main(String[] args) {

        // Get Singleton instance
        ChampionshipManager manager = ChampionshipManager.getInstance();

        // Create cars
        RallyCar gravelCar = new GravelCar("Toyota", "GR Yaris Rally1", 500, 320.5);
        RallyCar asphaltCar = new AsphaltCar("Hyundai", "i20 N Rally1", 510, 180.0);

        // Create drivers
        Driver ogier = new Driver("Sébastien Ogier", "France", gravelCar);
        Driver rovanpera = new Driver("Kalle Rovanperä", "Finland", gravelCar);
        Driver tanak = new Driver("Ott Tänak", "Estonia", asphaltCar);
        Driver neuville = new Driver("Thierry Neuville", "Belgium", asphaltCar);

        // Register drivers
        manager.registerDriver(ogier);
        manager.registerDriver(rovanpera);
        manager.registerDriver(tanak);
        manager.registerDriver(neuville);

        // Race 1 
        RallyRaceResult rallyFinland = new RallyRaceResult("Rally Finland", "Jyväskylä");

        rallyFinland.recordResult(ogier, 1, 25);
        rallyFinland.recordResult(tanak, 2, 18);
        rallyFinland.recordResult(rovanpera, 3, 15);
        rallyFinland.recordResult(neuville, 4, 12);

        manager.addRaceResult(rallyFinland);

        // Car switching 
        ogier.setCar(asphaltCar);
        rovanpera.setCar(asphaltCar);

        // Race 2 
        RallyRaceResult monteCarlo = new RallyRaceResult("Monte Carlo Rally", "Monaco");

        monteCarlo.recordResult(rovanpera, 1, 25);
        monteCarlo.recordResult(neuville, 2, 18);
        monteCarlo.recordResult(ogier, 3, 15);
        monteCarlo.recordResult(tanak, 4, 12);

        manager.addRaceResult(monteCarlo);

        // Standings
        System.out.println("===== CHAMPIONSHIP STANDINGS =====");
        List<Driver> drivers = manager.getDrivers();
        int poss = 1;
        for (Driver d : drivers) {
            System.out.println(poss + ". " + d.getName() + " (" + d.getCountry() + ") : " + d.getPoints() + " points"); 
            poss++;
        }


        // Leader
        System.out.println("\n===== CHAMPIONSHIP LEADER =====");
        Driver leader = manager.getLeadingDriver();
        System.out.println(leader.getName() + " with " + leader.getPoints() + " points");

        // Statistics
        System.out.println("\n===== CHAMPIONSHIP STATISTICS =====");

        System.out.println("Total Drivers: " + drivers.size());
        System.out.println("Total Races: " + ChampionshipStatistics.getTotalRacesHeld());

        double avg = ChampionshipStatistics.calculateAveragePointsPerDriver(drivers);
        System.out.printf("Average Points Per Driver: %.2f\n", avg);

        System.out.println("Most Successful Country: "
                + ChampionshipStatistics.findMostSuccessfulCountry(drivers));

        System.out.println("Total Championship Points: " + manager.getTotalChampionshipPoints());

        // Race Results
        System.out.println("\n===== RACE RESULTS =====");

        for (RallyRaceResult race : manager.getRaces()) {

            System.out.println("Race: " + race.getRaceName() + " (" + race.getLocation() + ")");

            List<Driver> results = race.getResults();
            int position = 1;

            for (Driver d : results) {
                System.out.println(" Position " + position + ": " +
                        d.getName() + " - " + race.getDriverPoints(d) + " points");
                position++;
            }
            System.out.println();
        }

        // Performance
        System.out.println("===== CAR PERFORMANCE RATINGS =====");
        System.out.println("Gravel Car Performance: " + gravelCar.calculatePerformance());
        System.out.println("Asphalt Car Performance: " + asphaltCar.calculatePerformance());
    }
}