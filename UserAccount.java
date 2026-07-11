import java.util.ArrayList;
import java.util.List;

public class UserAccount {
    private final String accountNumber;
    private final String password;
    private String name;
    private String address;
    private String contactNumber;
    private double balance;
    private final List<Transaction> transactionHistory;

    public UserAccount(String name, String address, String contactNumber, String password, double initialDeposit) {
        this.accountNumber = "ACC" + String.valueOf((int)((Math.random() * 900000) + 100000));
        this.name = name;
        this.address = address;
        this.contactNumber = contactNumber;
        this.password = password;
        this.balance = Math.max(0, initialDeposit);
        this.transactionHistory = new ArrayList<>();
        
        // Record the initial funding event
        recordTransaction("INITIAL_DEP", initialDeposit);
    }

    // Getters and Setters
    public String getAccountNumber() { return accountNumber; }
    public String getPassword() { return password; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public String getContactNumber() { return contactNumber; }
    public double getBalance() { return balance; }

    public void updateProfile(String name, String address, String contactNumber) {
        this.name = name;
        this.address = address;
        this.contactNumber = contactNumber;
    }

    public synchronized void recordTransaction(String type, double amount) {
        transactionHistory.add(new Transaction(type, amount, this.balance));
    }

    public synchronized boolean deposit(double amount) {
        if (amount <= 0) return false;
        this.balance += amount;
        recordTransaction("DEPOSIT", amount);
        return true;
    }

    public synchronized boolean withdraw(double amount) {
        if (amount <= 0 || amount > this.balance) return false;
        this.balance -= amount;
        recordTransaction("WITHDRAWAL", amount);
        return true;
    }

    public synchronized boolean transferOut(double amount, String recipientNum) {
        if (amount <= 0 || amount > this.balance) return false;
        this.balance -= amount;
        recordTransaction("TX_TO_" + recipientNum, amount);
        return true;
    }

    public synchronized void transferIn(double amount, String senderNum) {
        this.balance += amount;
        recordTransaction("TX_FROM_" + senderNum, amount);
    }

    public void printStatement() {
        System.out.println("\n========================================================");
        System.out.println("                 ACCOUNT STATEMENT                      ");
        System.out.println("========================================================");
        System.out.println("Account Holder : " + name);
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Current Balance: $" + String.format("%.2f", balance));
        System.out.println("--------------------------------------------------------");
        if (transactionHistory.isEmpty()) {
            System.out.println("   No transaction records found.");
        } else {
            for (Transaction tx : transactionHistory) {
                System.out.println(tx);
            }
        }
        System.out.println("========================================================\n");
    }
}