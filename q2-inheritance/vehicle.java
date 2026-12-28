//Estelle Naa Manko Nuekie Annang
//22433368
// Q2

public class Vehicle {

private final double registerationNumber;
private final int capacity;

protected double baseFare;

public static final double  RATE_PER_KM = 1.50;

public Vehicle(double registerationNumber, double capacity, double baseFare) {
    this.registerationNumber = registerationNumber;
    this.capacity = capacity;
    this.baseFare = baseFare;
}

public final String getRegistrationNumber() {
    return registrationNumber;
}

public int getCapacity() {
    return capacity;
}

public double calculateFare(double km) {
    return baseFare + (km * RATE_PER_KM);
}

public String getDetails() {
    return "Registration Number: " + registerationNumber + ", Capacity: " + capacity ;
}
}