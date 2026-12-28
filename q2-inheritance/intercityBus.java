//Estelle Naa Manko Nuekie Annang
//22433368
// Q2

public class IntercityBus extends Vehicle {

    private String company;

  
    public IntercityBus(String registerationNumber, int capacity, double baseFare, String company) {
        super(registerationNumber, capacity, baseFare);
        this.company = company;
    }

  public String getCompany() {
        return company;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + ", Company: " + company;
    }
}