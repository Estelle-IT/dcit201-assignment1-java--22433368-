//Estelle Naa Manko Nuekie Annang
//22433368
// Q3

public class Intern extends Employee {

    public Intern(String name, String staffId) {
        super(name, staffId, 1200);
    }

    @Override
    public double calculatePay() {
        return stipend;
    }

    @Override
    public String getRole() {
        return "Intern";
    }

}