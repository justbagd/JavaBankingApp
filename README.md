# SmartBank - Desktop Banking Application

A JavaFX-based banking application demonstrating object-oriented programming principles.

## Features
- Create Standard, Savings, and Credit accounts
- Deposit and withdraw money with validation
- View real-time account details and transaction history
- Savings accounts enforce $100 minimum balance
- Credit accounts support overdraft up to $1000 credit limit
- Custom exception handling for invalid operations

## Technologies
- Java 25
- JavaFX 25
- Object-Oriented Programming (Inheritance, Polymorphism, Encapsulation)

## Project Structure
```
src/SmartBanking/
├── BankAccount.java          # Base account class with transaction tracking
├── SavingsAccount.java       # Minimum balance enforcement
├── CreditAccount.java        # Credit limit with overdraft
├── Transaction.java          # Transaction records with timestamps
└── SmartBankingApp.java      # JavaFX GUI application
```

## How to Run

### Option 1: Using VS Code (Recommended)
1. Install Java Extension Pack in VS Code
2. Install JavaFX SDK from https://gluonhq.com/products/javafx/
3. Configure `.vscode/settings.json` with JavaFX path
4. Open `SmartBankingApp.java` and press F5

### Option 2: Command Line
Requires JavaFX SDK installed locally. See JavaFX setup documentation.
```

And **don't include the lib folder** - add to `.gitignore`:
```
# JavaFX libraries (too large for git)
lib/

## Usage
1. Click "Open Account" to create a new account
2. Select account type (Standard, Savings, or Credit)
3. Use dropdown to switch between accounts
4. Use Deposit/Withdraw buttons for transactions
5. View transaction history in real-time

## Course Information
- Course: INSY-4305 Java Programming
- Semester: Fall 2025

## Author
Kevin Lu
