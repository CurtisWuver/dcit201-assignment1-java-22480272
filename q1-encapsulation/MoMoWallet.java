/*
 * Name: Curtis Kafui Wuver
 * Student ID: 22480272
 * Question 1: Encapsulation
 */

public class MoMoWallet {

    public static final double DAILY_LIMIT = 5000.0;

    private final String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if(phoneNumber == null || !phoneNumber.matches("0\\d{9}")){
            throw new IllegalArgumentException("Invalid phone number");
        }
        if(pin == null || !pin.matches("\\d{4}")){
            throw new IllegalArgumentException("Invalid PIN");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    public boolean deposit(double amount) {
        if(amount <= 0){
            return false;
        }
        balance = balance + amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if(pin == null || !this.pin.equals(pin)){
            return false;
        }
        if(amount <= 0){
            return false;
        }
        if(amount > balance){
            return false;
        }
        if(withdrawnToday + amount > DAILY_LIMIT){
            return false;
        }
        balance = balance - amount;
        withdrawnToday = withdrawnToday + amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if(to == null || to == this){
            return false;
        }
        if(!withdraw(amount, pin)){
            return false;
        }
        to.deposit(amount);
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if(oldPin == null || !pin.equals(oldPin)){
            return false;
        }
        if(newPin == null || !newPin.matches("\\d{4}")){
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

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    @Override
    public String toString() {
        return ownerName + " (" + getMaskedPhone() + "): GHS " + String.format("%.2f", balance);
    }
}
