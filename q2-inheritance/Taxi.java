//Estelle Naa Manko Nuekie Annang
//22433368
// Q2

public class Taxi extends Vehicle {

    private String driverName;
    private String licenseNumber;

    Taxi (String reg, double baseFare, boolean airConditioned)
super(reg, 4, baseFare);
        this.airConditioned = airConditioned;

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);

        if (airConditioned) {
            fare += 1.20; // Additional charge for air-conditioned taxis
        }
        return fare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + ",| A/C: " + (airConditioned ? "Yes" : "No");
    }
}