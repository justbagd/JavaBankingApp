package SmartBanking;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private String type;
    private double amount;
    private LocalDateTime date;

    public Transaction(String type, double amount) {
        this.type = type;
        this.amount = amount;
        this.date = LocalDateTime.now();
    }
    // getter method
    public String getType(){
        return type;
    }
    public double getAmount(){
        return amount;

    }
    public LocalDateTime getDate(){
        return date;
    }
    

    // to string method
    @Override
    public String toString() {
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    String formattedDate = date.format(formatter);
    return String.format("%s | %s | $%.2f", formattedDate, type, amount);
}
    
}
