
// Name: Bernice Ganyo
// Student ID: 22444849
// Question: 2 - Inheritance

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle vehicle = new Vehicle("GR-1234-25", 4, 10.00);

        Trotro trotro = new Trotro("GR-5678-25", 14, 8.00, 5);

        Bus bus = new Bus("GR-9012-25", 40, 15.00, true);

        System.out.println(vehicle.getDetails());
        System.out.println("Fare: GH₵" + vehicle.calculateFare(10));

        System.out.println();

        System.out.println(trotro.getDetails());
        System.out.println("Fare: GH₵" + trotro.calculateFare(10));

        System.out.println();

        System.out.println(bus.getDetails());
        System.out.println("Fare: GH₵" + bus.calculateFare(10));
    }
}
