# DCIT 201 Assignment 1 (Java)

**Name:** Estelle Naa Manko Nuekie Annang
**Student ID:** 22433368
**Repository:** https://github.com/Estelle-IT/dcit201-assignment1-java--22433368-


## Question 1

### How to run
```
cd Q1
javac *.java
java WalletTest
```

### Output
```
Deposit 8000: true
Deposit -50: false
Withdraw 100, wrong PIN: false
Withdraw 500: true
Transfer 1000 to Kofi: true
Kofi withdraws 2000 (more than balance): false
Ama withdraws 4000 (breaks daily limit): false
Change Ama's PIN: true
Invalid phone caught: Phone number must be 10 digits starting with 0
Ama Mensah (024****567): GHS 6500.00
Kofi Boateng (020****543): GHS 1000.00
```

### In your README
**Why is there no `setBalance()` or `getPin()`?** The balance should change only through `deposit()`, `withdraw()` and `transfer()`, which check the rules and count transactions. A `setBalance()` would let any code skip those checks. A `getPin()` would let any code read the PIN and then withdraw or transfer money. The class only needs to compare a PIN, never to reveal it.

**What if `balance` were public?** Any class could write `wallet.balance = 1000000;` or `wallet.balance = -500;`. Money could be created or removed with no PIN, no daily limit and no transaction record.

**Assumptions:** a transfer counts as one transaction for the sender and, because it uses `deposit()`, one for the receiver. `withdrawnToday` is never reset, since the assignment does not ask for a new-day method.

## Question 2

### How to run
```
cd Q2
javac *.java
java VehicleTest
```

### Output
```
Reg: GW-1000-24 | Capacity: 7
Fare for 20 km: GHS 35.00
Reg: GR-1234-24 | Capacity: 15 | Route: Circle - Madina
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: WR-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 70.00
Reg: AS-1357-24 | Capacity: 30 | Company: VIP Transport | Wi-Fi: Yes
Fare for 20 km: GHS 105.00
```

### In your README
**Class hierarchy**
```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

**Compiler error when `Taxi` overrides `getRegistrationNumber()`**
```
Taxi.java:21: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```
The method is declared `final` in `Vehicle`, so no subclass may override it. This guarantees that every vehicle returns its real registration number.

## Question 3

### How to run
```
cd Q3
javac *.java
java PayrollTest
```

### Output
```
S001 | Akosua Frimpong | Salaried | GHS 4500.00
H002 | Kwame Asante | Hourly | GHS 4450.00
C003 | Efua Quansah | Commission | GHS 3500.00
I004 | Yaw Darko | Intern | GHS 1200.00
Total payroll: GHS 13650.00
Default bonus for Akosua Frimpong: GHS 450.00
15% bonus for Akosua Frimpong: GHS 675.00
Akosua Frimpong is on a fixed amount.
Kwame Asante worked 172.0 hours.
Efua Quansah sold GHS 30000.00.
Yaw Darko is on a fixed amount.
```

### In your README
**Compile-time polymorphism** is the overloading of `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)` in `Payroll`. The compiler picks the method from the arguments.

**Run-time polymorphism** is the overriding of `calculatePay()` and `getRole()` in the subclasses. It is used when `toString()` and `totalPayroll()` call those methods.

**Why does each employee print the correct role?** The array type `Employee[]` only controls which methods the compiler allows us to call. Each element still refers to its real object, such as an `Intern`. When `toString()` calls `getRole()`, Java chooses the method at run time from the object's actual class (dynamic binding).

## Question 4

### How to run
```
cd Q4
javac *.java
java NotificationTest
```

### Output
```
SMS to 0241234567: Lectures start on Monday. (cost GHS 0.05)
Email to ama@st.example.edu.gh: Your results are ready. (cost GHS 0.00)
Push to tok_a1b2c3d4e5: Quiz opens at 9am. (cost GHS 0.00)
FAILED: invalid SMS recipient: 12345
SMS to 0209876543: Reminder: all students must co... (cost GHS 0.10)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-11 08:00
Email to ama@st.example.edu.gh scheduled for 2027-01-11 08:00
SMS to 0209876543 scheduled for 2027-01-11 08:00
```

### In your README
**Compiler error for `new Notification(...)`**
```
NotificationTest.java:3: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hi");
                         ^
1 error
```
`Notification` is abstract: it has methods with no body (`getChannel()`, `isValidRecipient()`, `getCost()`), so a plain `Notification` would be incomplete. Only concrete subclasses can be created.

**Why is `Notification` an abstract class and `Schedulable` an interface?** All notifications are the same kind of thing and share fields, a constructor, getters and the `send()` logic, which an abstract class can hold. `Schedulable` is an ability that only some notifications have (SMS and email, not push). It holds no state, and a class can implement it in addition to extending `Notification`.

## Use of AI tools
I used Claude (an AI tool by Anthropic) to aid in understanding the topics and explained some concepts for an easier workflow. 
