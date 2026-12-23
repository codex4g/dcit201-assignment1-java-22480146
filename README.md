Student Name:   Ntremah Prince Obeng

Student ID: 22480146

GitHub Repository: https://github.com/codex4g/dcit201-assignment1-java-22480146.git

# **Question 1 – Encapsulation**

## **How to Compile and Run**

Open the terminal and navigate to the q1-encapsulation folder.

### **Compile the program:**

javac *.java

### **Run the program:**

java WalletTest

### **Program Output**

===== MOBILE MONEY WALLET TEST =====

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

### **Answers to the README Questions**

1. Why does the class have no setBalance() method?

The class has no setBalance() method because we don't want other classes changing the wallet balance directly. Instead, the balance should only change through methods such as deposit(), withdraw() and transfer().

2. Why does the class have no getPin() method?

The class has no getPin() method because the PIN is private and confidential. Allowing other classes to access it could expose the owner's security information.

3. What could go wrong if balance were public?

If balance were public, any other class could change it directly without following the wallet's rules. Someone could increase or decrease the balance without making a proper transaction. This would make the wallet insecure and unreliable.

AI Tool Declaration

I used ChatGPT to help me understand some new Java concepts like to, subString, ("//d{4}"), and many more , develop my understanding of the assignment and identify errors while working on the program.

