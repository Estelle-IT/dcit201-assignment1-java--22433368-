//Estelle Naa Manko Nuekie Annang
//22433368
// Q3

public class Employee {
    private String name;
    private String staffId;
    private long monthlySalary;

    public Employee(String name, String staffId) {
        this.name = name;
        this.staffId = staffId;
    }

    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    public double calculatePay() {
        return monthlySalary;
    }

    public String getRole() {
        return "Salaried";
    }
    
    @Override
    public String toString() {
        return "Staff ID: " + staffId + ", Name: " + name + ", Role: " + getRole() + " Pay: GHS " + calculatePay();
    }
}
