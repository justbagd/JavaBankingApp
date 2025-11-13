package SmartBanking;

public class SavingsAccount extends BankAccount {
    private static final double MINIMUM_BALANCE = 100.00; // minimum balance

    // contructor
    public SavingsAccount(String holderName, double initialBalance) {
        super(holderName, initialBalance);
    }

    // withdraw
    @Override
    public boolean withdraw(double amount) throws InvalidAmountException, InsufficientBalanceException{
        if (amount <= 0.0) {
            throw new InvalidAmountException("Amount must be >= 0.0");
        }
        if (balance - amount < MINIMUM_BALANCE){
            throw new InsufficientBalanceException("You must have a minimum balance of:" + MINIMUM_BALANCE);
        }
        balance -= amount;
        addTransaction("Withdraw", amount);
        return true;
    }

    // get account Type
    @Override
    public String getAccountType(){
        return "Savings";
    }
    @Override
    public String displayAccountDetails(){
        return String.format(
            "Full Name: %s%n" +
            "Account Number: %d%n" +
            "Account Type: %s%n" +
            "Account Balance: $%.2f%n" +
            "Minimum Balance: $%.2f",
            getHolderName(), 
            getAccountNumber(), 
            getAccountType(), 
            getBalance(), 
            MINIMUM_BALANCE
    );
}
}