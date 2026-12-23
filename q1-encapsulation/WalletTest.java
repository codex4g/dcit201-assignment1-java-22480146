/*
 * Name: Ntremah Prince Obeng
 * Student ID: 22480146
 * Question: 1-Encapsulation
 */

public class WalletTest {
    public static void main(String[] args) {
        System.out.println("----- MOBILE MONEY WALLET TEST -----");

        MoMoWallet wallet1 = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Kofi Asare", "0559876543", "5678");

        System.out.println("\nVALID DEPOSIT");
        System.out.println("Deposit GHS 8000: " + wallet1.deposit(8000));

        System.out.println("\nINVALID DEPOSIT");
        System.out.println("Deposit GHS -100: " + wallet1.deposit(-100));

        System.out.println("\nWRONG PIN WITHDRAWAL");
        System.out.println("Withdraw GHS 500 with wrong PIN: " + wallet1.withdraw(500, "9999"));

        System.out.println("\n4. SUCCESSFUL WITHDRAWAL");
        System.out.println("Withdraw GHS 1000: " + wallet1.withdraw(1000, "1234"));

        System.out.println("\nMONEY TRANSFER");
        System.out.println("Transfer GHS 500 to Kofi: " + wallet1.transfer(wallet2, 500, "1234"));

        System.out.println("\nWITHDRAWAL ABOVE BALANCE");
        System.out.println("Withdraw GHS 7000: " + wallet1.withdraw(7000, "1234"));

        System.out.println("\nDAILY WITHDRAWAL LIMIT");
        System.out.println("Withdraw GHS 4000: " + wallet1.withdraw(4000, "1234"));

        System.out.println("\nCHANGE PIN");
        System.out.println("Change PIN from 1234 to 4321: " + wallet1.changePin("1234", "4321"));
        System.out.println("Withdraw GHS 100 using new PIN: " + wallet1.withdraw(100, "4321"));

        System.out.println("\nINVALID PHONE NUMBER");
        try {
            MoMoWallet invalidWallet = new MoMoWallet("Kofi", "12345", "1111");
            System.out.println(invalidWallet);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid wallet rejected: " + e.getMessage());
        }

        System.out.println("\nFINAL WALLET DETAILS");
        System.out.println(wallet1);
        System.out.println(wallet2);

        System.out.println("\nWallet 1 transactions: " + wallet1.getTransactionCount());
        System.out.println("Wallet 2 transactions: " + wallet2.getTransactionCount());
        System.out.println("\n===== TEST COMPLETED =====");
    }
}