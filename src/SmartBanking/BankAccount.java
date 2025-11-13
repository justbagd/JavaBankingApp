package SmartBanking;
import java.util.ArrayList;

public class BankAccount {

    // variables
   private static int accountCounter = 1000;
   public int accountNumber;
   private String holderName;
   protected double balance;
   private ArrayList<Transaction> transactions;
   
   // constructor
   public BankAccount(String holderName, double initialBalance){
    this.accountNumber = ++accountCounter;
    this.holderName = holderName;
    this.balance = initialBalance;
    this.transactions = new ArrayList<>(); 

    if (initialBalance > 0){
        addTransaction("Initial Deposit", initialBalance);
    }


    }
    // helper constructor for new transaction
    protected void addTransaction(String type, double amount){
        transactions.add(new Transaction(type, amount));
    }



    // getter methods
    public String getHolderName(){
        return holderName;
    }
    public double getBalance(){
        return balance;
    }
    public int getAccountNumber(){
        return accountNumber;
    }
    public ArrayList<Transaction> getTransactions(){
        return transactions;
    }

    // deposit method
    public void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0.0) {
            throw new InvalidAmountException("Amount must be >= 0.0");
        }
        balance += amount;
        addTransaction("Deposit", amount);
    }

    // withdraw method

    public boolean withdraw(double amount) throws InvalidAmountException, InsufficientBalanceException {
        if (amount <= 0){
            throw new InvalidAmountException("Amount must be positive");
        }
        if (amount > balance){
            throw new InsufficientBalanceException("Insufficient balance");
        
        }
        balance -= amount;
        addTransaction("Withdraw", -amount);
        return true;
    }
    // account type

    public String getAccountType(){
        return "Standard";
    }
    // display account detauls

    public String displayAccountDetails(){
        return String.format(
            "Full Name: %s%n" +
            "Account Number: %d%n" +
            "Account Type: %s%n" +
            "Account Balance: $%.2f",
            getHolderName(), 
            getAccountNumber(), 
            getAccountType(), 
            getBalance()
    );
}
   
} // end of bankaccount

// custom exception classes
class InvalidAmountException extends Exception {
    public InvalidAmountException(String message){
        super(message);
    }
}
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message){
        super(message);
    }
}