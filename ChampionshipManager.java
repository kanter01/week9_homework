import java.util.*;

public class ChampionshipManager {

    private static ChampionshipManager instance;

    private List<Driver> drivers;
    private List<RallyRaceResult> races;

    public static int totalDrivers = 0;
    public static int totalRaces = 0;

    private ChampionshipManager() {
        drivers = new ArrayList<>();
        races = new ArrayList<>();
    }

    public static ChampionshipManager getInstance() {
        if (instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    public void registerDriver(Driver driver) {
        drivers.add(driver);
        totalDrivers++;
    }

    public void addRaceResult(RallyRaceResult result) {
        races.add(result);
        totalRaces++;
    }

    public List<Driver> getDriverStandings() {
        drivers.sort((a, b) -> b.getPoints() - a.getPoints());
        return drivers;
    }

    public Driver getLeadingDriver() {
        return getDriverStandings().get(0);
    }

    public int getTotalChampionshipPoints() {
        int sum = 0;
        for (Driver d : drivers) {
            sum += d.getPoints();
        }
        return sum;
    }

    public List<Driver> getDrivers() {
        return drivers;
    }

    public List<RallyRaceResult> getRaces() {
        return races;
    }
}