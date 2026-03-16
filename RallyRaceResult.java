import java.util.*;

public class RallyRaceResult implements RaceResult {

    private String raceName;
    private String location;
    private Map<Driver, Integer> results;

    public RallyRaceResult(String raceName, String location) {
        this.raceName = raceName;
        this.location = location;
        this.results = new HashMap<>();
    }

    public String getRaceName() {
        return raceName;
    }

    public String getLocation() {
        return location;
    }

    public void recordResult(Driver driver, int position, int points) {
        results.put(driver, points);
        driver.addPoints(points);
    }

    public int getDriverPoints(Driver driver) {
        return results.getOrDefault(driver, 0);
    }

    public List<Driver> getResults() {
        List<Driver> drivers = new ArrayList<>(results.keySet());
        drivers.sort((d1, d2) -> results.get(d2) - results.get(d1));
        return drivers;
    }

    public Map<Driver, Integer> getAllResults() {
        return results;
    }
}