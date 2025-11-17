package Bank;
public class BankAccount {
    private String accountHolder;
    private double balance;
    private static int accountNumberCounter = 1000;
    private int accountNumber;
    
    // Constructor
    public BankAccount(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        this.accountNumber = ++accountNumberCounter;
    }
    
    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited $" + amount + " to " + accountHolder + "'s account");
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }
    
    // Withdraw method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew $" + amount + " from " + accountHolder + "'s account");
        } else if (amount > balance) {
            System.out.println("Insufficient funds! Current balance: $" + balance);
        } else {
            System.out.println("Invalid withdrawal amount!");
        }
    }
    
    // Transfer method
    public void transfer(BankAccount targetAccount, double amount) {
        if (amount > 0 && amount <= balance) {
            this.withdraw(amount);
            targetAccount.deposit(amount);
            System.out.println("Transferred $" + amount + " to " + targetAccount.getAccountHolder());
        } else {
            System.out.println("Transfer failed! Insufficient funds or invalid amount.");
        }
    }
    
    // Getter methods
    public String getAccountHolder() {
        return accountHolder;
    }
    
    public double getBalance() {
        return balance;
    }
    
    public int getAccountNumber() {
        return accountNumber;
    }
    
    // Display account information
    public void displayAccountInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: $" + balance);
        System.out.println("------------------------");
    }
}