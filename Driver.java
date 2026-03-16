public class Driver {

    private String name;
    private String contry;
    private int points;
    private RallyCar car;

    public Driver(String name, String contry, RallyCar car){
        this.name = name;
        this.contry = contry;
        this.car = car;
    }

    public String getName(){
        return name;
    }

    public String getCountry(){
        return contry;
    }

    public int getPoints(){
        return points;
    }

    public RallyCar getCar(){
        return car;
    }

    public void setCar(RallyCar car){
        this.car = car;
    }

    public void addPoints(int points){
        this.points += points;
    }

}
