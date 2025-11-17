import Bank.BankAccount;

public class BankApp {
    public static void main(String[] args) {
        // Create bank accounts
        BankAccount account1 = new BankAccount("John Doe", 1000.0);
        BankAccount account2 = new BankAccount("Jane Smith", 1500.0);
        
        // Display initial balances
        System.out.println("=== Initial Account Details ===");
        account1.displayAccountInfo();
        account2.displayAccountInfo();
        
        // Perform transactions
        System.out.println("\n=== Transactions ===");
        account1.deposit(200.0);
        account2.withdraw(300.0);
        account1.withdraw(500.0); // This might fail if insufficient funds
        
        // Transfer money between accounts
        System.out.println("\n=== Transfer ===");
        account1.transfer(account2, 100.0);
        
        // Final account details
        System.out.println("\n=== Final Account Details ===");
        account1.displayAccountInfo();
        account2.displayAccountInfo();
    }
}