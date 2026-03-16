public class GravelCar extends RallyCar{
    
    private double suspencionTraverl;

    public GravelCar(String make, String model, int horsepower, double suspencionTraverl){
        super(make, model, horsepower);
        this.suspencionTraverl = suspencionTraverl;
    }

    public double getSuspencionTraverl(){
        return suspencionTraverl;
    }

    public double calculatePerformance(){
     return getHorsepower() * 0.5 + suspencionTraverl * 3 + 35;
    }
}
