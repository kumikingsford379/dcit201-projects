// Name: Kumi Kingsford
// Student ID: 22482205
// Question 1: Encapsulation

public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    
    public static final double DAILY_LIMIT = 5000.0;
    
    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        // Validate phone number: must be 10 digits starting with 0
        if (phoneNumber == null || phoneNumber.length() != 10 || 
            !phoneNumber.startsWith("0") || !phoneNumber.matches("\\d{10}")) {
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0");
        }
        
        // Validate PIN: must be exactly 4 digits
        if (pin == null || pin.length() != 4 || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits");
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
    
    public boolean withdraw(double amount, String pin) {
        // Check if PIN is correct
        if (!this.pin.equals(pin)) {
            return false;
        }
        
        // Check if amount is valid
        if (amount <= 0) {
            return false;
        }
        
        // Check if sufficient balance
        if (amount > balance) {
            return false;
        }
        
        // Check if daily limit would be exceeded
        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }
        
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }
    
    public boolean transfer(MoMoWallet to, double amount, String pin) {
        // Check for null receiver
        if (to == null) {
            return false;
        }
        
        // Check for transfer to same wallet
        if (to == this) {
            return false;
        }
        
        // Try to withdraw from this wallet
        if (!this.withdraw(amount, pin)) {
            return false;
        }
        
        // Deposit to receiver's wallet
        if (!to.deposit(amount)) {
            // If deposit fails, refund the withdrawal
            this.balance += amount;
            this.withdrawnToday -= amount;
            this.transactionCount--;
            return false;
        }
        
        return true;
    }
    
    public boolean changePin(String oldPin, String newPin) {
        // Check if old PIN is correct
        if (!this.pin.equals(oldPin)) {
            return false;
        }
        
        // Validate new PIN: must be exactly 4 digits
        if (newPin == null || newPin.length() != 4 || !newPin.matches("\\d{4}")) {
            return false;
        }
        
        this.pin = newPin;
        return true;
    }
    
    // Getters only - no setters for balance or PIN
    public String getOwnerName() {
        return ownerName;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    public double getBalance() {
        return balance;
    }
    
    public int getTransactionCount() {
        return transactionCount;
    }
    
    public String getMaskedPhone() {
        // Format: 024****567
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }
    
    @Override
    public String toString() {
        return String.format("%s (%s): GHS %.2f", ownerName, getMaskedPhone(), balance);
    }
}
