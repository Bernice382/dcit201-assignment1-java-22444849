/*
Name: Bernice Ganyo
Student ID: 22444849
Question: Q1 - Encapsulation
*/

public class WalletTest {

    public static void main(String[] args) {

        MoMoWallet wallet1 = new MoMoWallet("Bernice", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Ama", "0551234567", "5678");

        System.out.println("INITIAL WALLET");
        System.out.println(wallet1);

        System.out.println("\nDEPOSIT TEST");
        System.out.println("Deposit GH₵1000: " + wallet1.deposit(1000));

        System.out.println("\nWITHDRAWAL TEST");
        System.out.println("Withdraw GH₵200: " + wallet1.withdraw(200, "1234"));

        System.out.println("\nTRANSFER TEST");
        System.out.println("Transfer GH₵300: " + wallet1.transfer(wallet2, 300, "1234"));

        System.out.println("\nINVALID TRANSACTION TEST");
        System.out.println("Withdraw with wrong PIN: " + wallet1.withdraw(100, "0000"));
        System.out.println("Deposit negative amount: " + wallet1.deposit(-50));

        System.out.println("\nFINAL WALLET DETAILS");
        System.out.println(wallet1);
        System.out.println(wallet2);
    }
}