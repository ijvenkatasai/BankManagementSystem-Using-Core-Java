import java.util.HashMap;
import java.util.Map;

public class BankService {
    private final Map<String, UserAccount> database = new HashMap<>();

    public UserAccount registerUser(String name, String address, String contact, String password, double deposit) {
        UserAccount account = new UserAccount(name, address, contact, password, deposit);
        database.put(account.getAccountNumber(), account);
        return account;
    }

    public UserAccount authenticate(String accountNumber, String password) {
        UserAccount account = database.get(accountNumber);
        if (account != null && account.getPassword().equals(password)) {
            return account;
        }
        return null;
    }

    public UserAccount getAccount(String accountNumber) {
        return database.get(accountNumber);
    }

    public boolean processTransfer(UserAccount sender, String recipientNum, double amount) {
        UserAccount recipient = database.get(recipientNum);
        
        if (recipient == null) {
            System.out.println("❌ Error: Recipient account code not found within system registry.");
            return false;
        }
        if (sender.getAccountNumber().equals(recipientNum)) {
            System.out.println("❌ Error: Origin and destination accounts match. Self-transfers denied.");
            return false;
        }
        
        // Execute operational sequence natively inside isolated thread steps
        if (sender.transferOut(amount, recipientNum)) {
            recipient.transferIn(amount, sender.getAccountNumber());
            System.out.println("✅ System Transfer Executed Successfully!");
            System.out.printf("   [Sender] %s New Balance: $%.2f\n", sender.getName(), sender.getBalance());
            System.out.printf("   [Recipient] %s New Balance: $%.2f\n", recipient.getName(), recipient.getBalance());
            return true;
        } else {
            System.out.println("❌ Error: Transaction failed. Verify if funds cover requested amount.");
            return false;
        }
    }
}