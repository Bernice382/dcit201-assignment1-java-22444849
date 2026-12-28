

// Name: Bernice Ganyo
// Student ID: 22444849
// Question: 2 - Inheritance

public class Bus extends Vehicle {

    private boolean airConditioned;

    public Bus(String registrationNumber, int capacity,
               double baseFare, boolean airConditioned) {
        super(registrationNumber, capacity, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double distance) {
        double fare = super.calculateFare(distance);

        if (airConditioned) {
            fare += 5.00;
        }

        return fare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Air Conditioned: " + airConditioned;
    
    }
}
