import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private final String timestamp;
    private final String type;
    private final double amount;
    private final double resultingBalance;

    public Transaction(String type, double amount, double resultingBalance) {
        this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        this.type = type;
        this.amount = amount;
        this.resultingBalance = resultingBalance;
    }

    @Override
    public String toString() {
        return String.format("[%s] %-12s | Amount: $%-8.2f | Balance: $%.2f", 
                timestamp, type, amount, resultingBalance);
    }
}