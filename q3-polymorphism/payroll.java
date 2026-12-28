// Estelle Naa Manko Nuekie Annang
// 22433368
// Q3

public class Payroll{

    public static double totalPayroll(Employee[] staff) {

        double total = 0;

        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }

public static double calculateBonus(Employee e){
    return e.calculatePay() * 0.10;
}

public static double calculateBonus(Employee e,double percent){
    return e.calculatePay() * (percent / 100);

 public static String describe(Employee e) {

        if (e instanceof HourlyEmployee h) {

            return h.getName() +
                   " worked " + h.getHoursWorked() + " hours.";

        } else if (e instanceof CommissionEmployee c) {

            return c.getName() +
                   " made sales of GHS " + c.getSalesTotal();

        } else if (e instanceof Intern) {

            return e.getName() +
                   " receives a fixed amount of GHS 1200.";

        } else {

            return e.getName() +
                   " is a salaried employee.";
        }
    }
}