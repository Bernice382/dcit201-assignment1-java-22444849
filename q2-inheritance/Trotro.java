
// Name: Bernice Ganyo
// Student ID: 22444849
// Question: 2 - Inheritance

public class Trotro extends Vehicle {

    private int numberOfStops;

    public Trotro(String registrationNumber, int capacity,
                  double baseFare, int numberOfStops) {
        super(registrationNumber, capacity, baseFare);
        this.numberOfStops = numberOfStops;
    }

    @Override
    public double calculateFare(double distance) {
        return super.calculateFare(distance) + (numberOfStops * 0.50);
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Stops: " + numberOfStops;
    }
}