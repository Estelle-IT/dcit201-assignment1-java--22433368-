//Estelle Naa Manko Nuekie Annang
//22433368
// Q2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Vehicle("GW-1000-24", 7, 5.0),
            new Trotro("GR-1234-24", 15, 3.0, "Circle - Madina"),
            new Taxi("GT-5678-23", 10.0, true),
            new IntercityBus("WR-2468-22", 45, 40.0, "STC"),
            new VipBus("AS-1357-24", 30, 40.0, "VIP Transport", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", v.calculateFare(20));
        }
    }
}
