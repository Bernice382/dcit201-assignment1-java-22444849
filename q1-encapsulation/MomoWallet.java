
/*
 * Name: Bernice Ganyo
 * Student ID: [22444849]
 * Question: Q1 - Encapsulation
 */

public class MoMoWallet {

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public static final double DAILY_LIMIT = 5000.0;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {

        if (phoneNumber == null || !phoneNumber.matches("0[0-9]{9}")) {
            throw new IllegalArgumentException("Invalid phone number");
        }

        if (pin == null || !pin.matches("[0-9]{4}")) {
            throw new IllegalArgumentException("PIN must contain exactly 4 digits");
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
            return false;
        }

        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String enteredPin) {

        if (!pin.equals(enteredPin)) {
            return false;
        }

        if (amount <= 0 || amount > balance) {
            return false;
        }

        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;

        return true;
    }

    public boolean transfer(MoMoWallet receiver, double amount, String enteredPin) {

        if (receiver == null || receiver == this) {
            return false;
        }

        if (amount <= 0 || !pin.equals(enteredPin)) {
            return false;
        }

        if (amount > balance || withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }

        if (withdraw(amount, enteredPin)) {
            receiver.deposit(amount);
            return true;
        }

        return false;
    }

    public boolean changePin(String oldPin, String newPin) {

        if (!pin.equals(oldPin)) {
            return false;
        }

        if (newPin == null || !newPin.matches("[0-9]{4}")) {
            return false;
        }

        if (pin.equals(newPin)) {
            return false;
        }

        pin = newPin;
        return true;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public double getWithdrawnToday() {
        return withdrawnToday;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        return "******" + phoneNumber.substring(6);
    }

    @Override
    public String toString() {
        return "Mobile Money Wallet" +
                "\nOwner Name: " + ownerName +
                "\nPhone Number: " + getMaskedPhone() +
                "\nBalance: GH₵" + String.format("%.2f", balance) +
                "\nWithdrawn Today: GH₵" + String.format("%.2f", withdrawnToday) +
                "\nTransaction Count: " + transactionCount;
    }
}
