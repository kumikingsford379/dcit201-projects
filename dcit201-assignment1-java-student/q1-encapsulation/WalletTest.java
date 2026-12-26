// Name: Kumi Kingsford
// Student ID: 22482205
// Question 1: Encapsulation - Test Program

public class WalletTest {
    public static void main(String[] args) {
        System.out.println("=== MOBILE MONEY WALLET TEST ===\n");
        
        // Create two wallets
        MoMoWallet wallet1 = new MoMoWallet("Ama Mensah", "0244567890", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Kofi Asante", "0201234567", "5678");
        
        System.out.println("Created two wallets:");
        System.out.println(wallet1);
        System.out.println(wallet2);
        System.out.println();
        
        // Test valid deposit
        System.out.println("Test 1: Valid deposit of GHS 2000 to Ama's wallet");
        boolean result = wallet1.deposit(2000);
        System.out.println("Result: " + (result ? "SUCCESS" : "FAILED"));
        System.out.println(wallet1);
        System.out.println();
        
        // Test invalid deposit (zero or negative)
        System.out.println("Test 2: Invalid deposit of GHS -500 to Ama's wallet");
        result = wallet1.deposit(-500);
        System.out.println("Result: " + (result ? "SUCCESS" : "FAILED"));
        System.out.println(wallet1);
        System.out.println();
        
        // Test withdrawal with wrong PIN
        System.out.println("Test 3: Withdrawal with wrong PIN");
        result = wallet1.withdraw(500, "9999");
        System.out.println("Result: " + (result ? "SUCCESS" : "FAILED"));
        System.out.println(wallet1);
        System.out.println();
        
        // Test successful withdrawal
        System.out.println("Test 4: Successful withdrawal of GHS 300 with correct PIN");
        result = wallet1.withdraw(300, "1234");
        System.out.println("Result: " + (result ? "SUCCESS" : "FAILED"));
        System.out.println(wallet1);
        System.out.println();
        
        // Test transfer between wallets
        System.out.println("Test 5: Transfer GHS 500 from Ama to Kofi");
        result = wallet1.transfer(wallet2, 500, "1234");
        System.out.println("Result: " + (result ? "SUCCESS" : "FAILED"));
        System.out.println("Ama: " + wallet1);
        System.out.println("Kofi: " + wallet2);
        System.out.println();
        
        // Test withdrawal larger than balance
        System.out.println("Test 6: Withdrawal larger than balance (GHS 5000)");
        result = wallet1.withdraw(5000, "1234");
        System.out.println("Result: " + (result ? "SUCCESS" : "FAILED"));
        System.out.println(wallet1);
        System.out.println();
        
        // Test daily limit
        System.out.println("Test 7: Testing daily limit");
        wallet1.deposit(5000); // Add more money
        System.out.println("Deposited GHS 5000. Balance: " + wallet1.getBalance());
        System.out.println("Attempting to withdraw GHS 4500 (total withdrawn would be 4800)");
        result = wallet1.withdraw(4500, "1234");
        System.out.println("Result: " + (result ? "SUCCESS" : "FAILED"));
        System.out.println(wallet1);
        System.out.println();
        
        // Test PIN change
        System.out.println("Test 8: Change PIN from 1234 to 4321");
        result = wallet1.changePin("1234", "4321");
        System.out.println("Result: " + (result ? "SUCCESS" : "FAILED"));
        System.out.println("Testing old PIN (should fail):");
        result = wallet1.withdraw(100, "1234");
        System.out.println("Result: " + (result ? "SUCCESS" : "FAILED"));
        System.out.println("Testing new PIN (should succeed):");
        result = wallet1.withdraw(100, "4321");
        System.out.println("Result: " + (result ? "SUCCESS" : "FAILED"));
        System.out.println(wallet1);
        System.out.println();
        
        // Test invalid phone number
        System.out.println("Test 9: Create wallet with invalid phone number");
        try {
            MoMoWallet invalidWallet = new MoMoWallet("Invalid User", "123456", "1234");
            System.out.println("ERROR: Should have thrown exception!");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught exception: " + e.getMessage());
        }
        System.out.println();
        
        // Test invalid PIN
        System.out.println("Test 10: Create wallet with invalid PIN");
        try {
            MoMoWallet invalidWallet = new MoMoWallet("Invalid User", "0244567890", "12");
            System.out.println("ERROR: Should have thrown exception!");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught exception: " + e.getMessage());
        }
        System.out.println();
        
        // Final state
        System.out.println("=== FINAL WALLET STATE ===");
        System.out.println(wallet1 + " | Transactions: " + wallet1.getTransactionCount());
        System.out.println(wallet2 + " | Transactions: " + wallet2.getTransactionCount());
    }
}
