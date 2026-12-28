// Estelle Naa Manko Nuekie Annang 
// 22433368
// Q1

public class MoMoWallet {

    // Private variables
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public static final double DAILY_LIMIT = 5000.00;

    // Constructor logic here
    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (phoneNumber == null || phoneNumber.length() != 10
                || !phoneNumber.startsWith("0")
                || !phoneNumber.matches("\\d{10}")) {
            throw new IllegalArgumentException(
                "Phone number must be 10 digits starting with 0."
            );
        }

        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException(
                "PIN must contain exactly 4 digits."
            );
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false; // Invalid deposit amount
        }

        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (pin == null || !pin.equals(this.pin)) {
            return false; // Invalid PIN
        }

        if (amount <= 0) {
            return false; // Invalid withdrawal amount
        }

        if (amount > balance) {
            return false; // Insufficient funds
        }

        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false; // Exceeds daily limit
        }

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(double amount, String pin, MoMoWallet to) {
        if (to == null || to == this) {
            return false; // Invalid recipient
        }

        if (!this.withdraw(amount, pin)) {
            return false; // Withdrawal failed
        }

        to.deposit(amount);
        return true;
    }
}
