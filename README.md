Student Name:   Ntremah Prince Obeng

Student ID: 22480146

GitHub Repository: https://github.com/codex4g/dcit201-assignment1-java-22480146.git

# Question 1 – Encapsulation

## How to Compile and Run

Open the terminal and navigate to the q1-encapsulation folder.

### Compile the program:

javac *.java

### Run the program:

java WalletTest

## Program Output

----- MOBILE MONEY WALLET TEST -----

VALID DEPOSIT
   Deposit GHS 8000: true

INVALID DEPOSIT
   Deposit GHS -100: false

WRONG PIN WITHDRAWAL
   Withdraw GHS 500 with wrong PIN: false

SUCCESSFUL WITHDRAWAL
   Withdraw GHS 1000: true

MONEY TRANSFER
   Transfer GHS 500 to Kofi: true

WITHDRAWAL ABOVE BALANCE
   Withdraw GHS 7000: false

DAILY WITHDRAWAL LIMIT
   Withdraw GHS 4000: false

CHANGE PIN
   Change PIN from 1234 to 4321: true
   Withdraw GHS 100 using new PIN: true

INVALID PHONE NUMBER
   Invalid wallet rejected: Phone number must be 10 digits and start with 0.

FINAL WALLET DETAILS
    Ama Mensah (024****567): GHS 6400.00
    Kofi Asare (055****543): GHS 500.00

Wallet 1 transactions: 4
Wallet 2 transactions: 1

===== TEST COMPLETED =====

## Answers to the README Questions

### **Why does the class have no setBalance() method?**

The class has no setBalance() method because we don't want other classes changing the wallet balance directly. Instead, the balance should only change through methods such as deposit(), withdraw() and transfer().

### **Why does the class have no getPin() method?**

The class has no getPin() method because the PIN is private and confidential. Allowing other classes to access it could expose the owner's security information.

### **What could go wrong if balance were public?**

If balance were public, any other class could change it directly without following the wallet's rules. Someone could increase or decrease the balance without making a proper transaction. This would make the wallet insecure and unreliable.


# Question 2 – Inheritance

## How to Compile and Run

Open the terminal and navigate to the `q2-inheritance` folder.

### Compile the program:

javac *.java

### Run the program:

java VehicleTest

## Program Output

----- TRANSPORT FARE TEST -----

Reg: GR-1234-24 | Capacity: 15 | Route: Madina to Circle
Fare for 20 km: GHS 21.00

Reg: GR-5678-25 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

Reg: GR-9012-26 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 60.00

Reg: GR-3456-27 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 120.00

===== TEST COMPLETED =====

## Answers to the README Questions

### **Class Hierarchy**

                  Vehicle
                /   |    \
          Trotro  Taxi  IntercityBus
                              |
                            VipBus

### **Why can't getRegistrationNumber() be overridden in Taxi?**

The getRegistrationNumber() method in the Vehicle class is declared as final. In Java, a final method cannot be overridden by a subclass. This helps prevent subclasses from changing the behaviour of that method.

### **Compiler Error**

When I tried to override getRegistrationNumber() in the Taxi class, Java produced this error:

getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public String getRegistrationNumber() {
^
overridden method is final

This error occurred because the method was declared as final in the parent class, Vehicle.

# Question 3 – Polymorphism

## How to Compile and Run

### Compile the program:

javac *.java

### Run the program:

java PayrollTest

## Program Output

----- STAFF PAYROLL SYSTEM -----

Staff ID: ST001 | Name: Ama Mensah | Role: Salaried | Pay: GHS 5000.00

Staff ID: ST002 | Name: Kojo Asare | Role: Hourly | Pay: GHS 4750.00

Staff ID: ST003 | Name: Akosua Boateng | Role: Commission | Pay: GHS 4000.00

Staff ID: ST004 | Name: Yaw Osei | Role: Intern | Pay: GHS 1200.00

----- PAYROLL SUMMARY -----

Total Payroll: GHS 14950.00

10% Bonus for Akosua Boateng: GHS 400.00

15% Bonus for Akosua Boateng: GHS 600.00

----- EMPLOYEE DESCRIPTIONS -----

Ama Mensah receives a fixed monthly salary.

Kojo Asare works 180.0 hours.

Akosua Boateng has sales of GHS 20000.00.

Yaw Osei receives a fixed stipend of GHS 1200.00.

===== TEST COMPLETED =====

## Answers to the README Questions

### **What is the difference between compile-time polymorphism and runtime polymorphism?**

Compile-time polymorphism occurs when methods have the same name but different parameters. Java determines which method to use during compilation. An example in this program is the overloaded calculateBonus() methods.

Runtime polymorphism occurs when a subclass overrides a method inherited from its parent class. Java determines which version to execute at runtime based on the actual object. An example is the different calculatePay() methods in Employee, HourlyEmployee and CommissionEmployee.

### **Why does the correct role get printed even though the array is declared as Employee[]?**

The array can store different employee objects because HourlyEmployee, CommissionEmployee and Intern inherit from Employee. Although the array is declared as Employee[], each object retains its actual class type. Java uses runtime polymorphism to call the correct overridden getRole() and calculatePay() methods for each object.

# Question 4 – Abstraction

## How to Compile and Run

### Compile the program:

javac *.java

### Run the test program:

java NotificationTest

## Program Output

----- SENDING NOTIFICATIONS -----

SENT via SMS to 0241234567 | Message: Your account has been cred... | Cost: GHS 0.05

SENT via Email to student@example.com | Message: Your examination results ar... | Cost: GHS 0.00

SENT via Push to tok_12345678 | Message: You have received a new not... | Cost: GHS 0.00

FAILED: Invalid recipient for SMS notification.

SENT via SMS to 0551234567 | Message: This is a very long SMS mess... | Cost: GHS 0.10

Total Notification Cost: GHS 0.15

----- SCHEDULING NOTIFICATIONS -----

SMS to 0241234567 scheduled for 2026-12-27 10:00 AM

Email to student@example.com scheduled for 2026-12-27 10:00 AM

SMS to 0551234567 scheduled for 2026-12-27 10:00 AM

===== TEST COMPLETED =====

## Answers to the README Questions

### **What happens when you try to create an object of the abstract Notification class?**

When I try to create an object directly using the Notification class, Java produces a compilation error because Notification is an abstract class. Abstract classes cannot be instantiated directly.

For example:

Notification n = new Notification("0241234567", "Hello");

The compiler reports that Notification is abstract and cannot be instantiated.

### **2. What is the difference between an abstract class and an interface?**

An abstract class can contain instance variables, constructors, concrete methods and abstract methods. It is used as a common parent for related classes.

An interface defines a set of methods that implementing classes must provide. A class can implement multiple interfaces.

In this assignment, Notification is an abstract class because SMS, email and push notifications share common properties and behaviour. Schedulable is an interface because it defines the scheduling ability that SMS and email notifications have, but push notifications do not.

## AI Tool Declaration

I used ChatGPT to help me to no know and understand some new Java concepts like to, subString, ("//d{4}"), String formatting, instanceOf and many more , develop my understanding of the assignment and identify errors while working on the program.