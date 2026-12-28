//Estelle Naa Manko Nuekie Annang
//22433368
// Q3

public class HourlyEmployee extends Employee {

private double hourlyRate;
private int hoursWorked;

public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
    super(name, staffId, 0);
    this.hourlyRate = hourlyRate;
    this.hoursWorked = hoursWorked;
}

@Override 
public double calculatePay(){

    if (hoursWorked <= 160) {
        return hoursWorked * hoursWorked;
    } else {
       return (160 * hourlyRate) + ((hoursWorked - 160) * hourlyRate * 1.5);
    }
}

@Override 
public String getRole() {
    return "Hourly";
}

public double getHourlyWorked() {
    return hoursWorked;
}
}