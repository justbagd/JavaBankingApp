package SmartBanking;

public class CreditAccount extends BankAccount {
    private double creditLimit;

    public CreditAccount(String holderName, double initialBalance, double creditLimit){
        super(holderName, initialBalance);
        this.creditLimit = creditLimit;


    }
    // getter method
    public double getCreditLimit(){
        return creditLimit;
    }
    public double getAvailableCredit(){
        return creditLimit + balance;

    }

    // Override methods
    @Override
    public boolean withdraw(double amount) throws InvalidAmountException, InsufficientBalanceException{
        if (amount <= 0.0){
            throw new InvalidAmountException("Must enter a positive amount");

        }
        if (balance - amount < -creditLimit) {
            throw new InsufficientBalanceException("You are exceeding your credit limit of: " +creditLimit);

        }
        balance -= amount;
        addTransaction("Withdraw", amount);
        return true;
    }

    
    @Override
    public String getAccountType(){
        return "Credit";

    }
    @Override
    public String displayAccountDetails(){
        return String.format(
        "Full Name: %s%n" +
        "Account Number: %d%n" +
        "Account Type: %s%n" +
        "Account Balance: $%.2f%n" +
        "Credit Limit: $%.2f%n" +
        "Available Credit: $%.2f",
        getHolderName(), 
        getAccountNumber(), 
        getAccountType(), 
        getBalance(), 
        getCreditLimit(), 
        getAvailableCredit()
    );
}
}
