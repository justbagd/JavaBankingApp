package SmartBanking;

import java.util.ArrayList;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class SmartBankingApp extends Application {

    // Store all accounts
    private ArrayList<BankAccount> accounts = new ArrayList<>();
    private BankAccount currentAccount = null;

    // UI Components
    private ComboBox<String> accountSelector;
    private TextArea accountDetailsArea;
    private TextArea transactionHistoryArea;
    private Label statusLabel;

    // Entry point
    public static void main(String[] args) {
        launch(args);
    }

    // start method
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("SmartBank - Desktop Banking Application");

        // Create main layout
        BorderPane mainLayout = new BorderPane();
        mainLayout.setPadding(new Insets(15));

        // TODO: Add top section (account selector)
        HBox topSelection = createTopSection();
        mainLayout.setTop(topSelection);

        // TODO: Add center section (account details & transactions)
        VBox centerSelection = createCenterSection();
        mainLayout.setCenter(centerSelection);

        // TODO: Add bottom section (buttons)
        HBox bottomSelection = createBottomSection();
        mainLayout.setBottom(bottomSelection);

        Scene scene = new Scene(mainLayout, 800, 600);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    // code

    // helper method to show alerts
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private HBox createTopSection() {
        HBox topBox = new HBox(10); // 10 spacing between items
        topBox.setPadding(new Insets(0, 0, 15, 0)); // top , right, bottom, left

        // select account label
        Label accountLabel = new Label("Select Account:");

        // account select
        accountSelector = new ComboBox<>();
        accountSelector.setPromptText("No account selected");
        accountSelector.setOnAction(e -> selectAccount());

        // refresh button
        Button refreshButton = new Button("Refresh");
        refreshButton.setOnAction(e -> refreshAccountDetails());

        // add elements to section
        topBox.getChildren().addAll(accountLabel, accountSelector, refreshButton);

        //

        return topBox;
    }
    private void selectAccount(){
        String selected = accountSelector.getValue();

        if (selected == null) return;

        // get account number
        String afterHash = selected.split("#")[1];
        String accountNbmString = afterHash.split(" ")[0];

        // convert string to int
        int accountNum = Integer.parseInt(accountNbmString);

        // find matching account
        for (int i = 0; i < accounts.size(); i++){
            BankAccount account = accounts.get(i);

            // check if account number match
            if (account.accountNumber == accountNum){

                // set current account to account
                currentAccount = account;
                break;
            }
        }
        // update display
        refreshAccountDetails();
    }

    private VBox createCenterSection() {
        VBox centerBox = new VBox(10);
        centerBox.setPadding(new Insets(0, 0, 15, 0));

        // accountDetailLabel
        Label accountDetailLabel = new Label("Account Details:");

        // accountDetailsArea
        accountDetailsArea = new TextArea();
        accountDetailsArea.setPrefSize(250, 200);
        accountDetailsArea.setEditable(false);
        // transactionDetailLabel
        Label transactionLabel = new Label("Transaction history:");

        // transactionDetailTextArea
        transactionHistoryArea = new TextArea();
        transactionHistoryArea.setPrefSize(250, 200);
        transactionHistoryArea.setEditable(false);
        // add elements to section
        centerBox.getChildren().addAll(accountDetailLabel, accountDetailsArea, transactionLabel, transactionHistoryArea);

        return centerBox;
    }

    private HBox createBottomSection() {
        HBox bottomBox = new HBox(10);
        bottomBox.setPadding(new Insets(0, 0, 15, 0));

        // deposit button
        Button deposit = new Button("Deposit");
        deposit.setOnAction(e -> handleDeposit());

        // withdraw button
        Button withdraw = new Button("Withdraw");
        withdraw.setOnAction(e -> handleWithdraw());

        // open account button
        Button openAccount = new Button("Open Account");
        openAccount.setOnAction(e -> handleOpenAccount());

        // add elements to section
        bottomBox.getChildren().addAll(deposit, withdraw, openAccount);

        return bottomBox;
    }
    private void handleWithdraw(){
        if (currentAccount == null){
            showAlert("Error", "Please enter account first");
            return;
        }

        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Withdraw");
        dialog.setHeaderText("Account" + currentAccount.getHolderName());
        dialog.setContentText("Enter withdraw amount");

        // show dialog and call method
        dialog.showAndWait().ifPresent(amountStr -> {
            try {
                // convert to double
               double amount = Double.parseDouble(amountStr);

               // call on withdraw
               currentAccount.withdraw(amount);

               // refresh display
               refreshAccountDetails();


            } catch (NumberFormatException e) {
                showAlert("Error", "Please enter a valid number");
            } catch (InvalidAmountException | InsufficientBalanceException e) {
                showAlert("Error", e.getMessage());
            }
        });
    }
    private void handleDeposit(){
        if (currentAccount == null){
            showAlert("Error", "Please enter account first");
            return; 
        }

        // create dialog box
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Deposit");
        dialog.setHeaderText("Account" + currentAccount.getHolderName());
        dialog.setContentText("Enter deposit amount");

        // show dialog wait for input
        dialog.showAndWait().ifPresent(amountStr -> {
            try {
                // convert str to double
                double amount = Double.parseDouble(amountStr);

                // call on deposit
                currentAccount.deposit(amount);

                // refresh display
                refreshAccountDetails();
                
            } catch (NumberFormatException e) {
                showAlert("Error", "Please enter a valid number");

            }catch (InvalidAmountException e) {
                showAlert("Error", e.getMessage());
            }

        });
    }

    private void handleOpenAccount(){

        // create dialog box
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Open Account");
        dialog.setHeaderText("Enter account details");

        // get user input
        TextField nameField = new TextField();
        ComboBox<String> typeBox = new ComboBox<>();
        typeBox.getItems().addAll("Standard","Savings","Credit");
        TextField balanceField = new TextField();

        // create grid pane for elements
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.add(new Label("Full Name:"), 0, 0);
        grid.add(nameField, 1, 0);
        grid.add(new Label("Account Type"), 0, 1);
        grid.add(typeBox,1 , 1);
        grid.add(new Label("Initial Balance"), 0, 2);
        grid.add(balanceField, 1, 2);

        dialog.getDialogPane().setContent(grid);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        // show dialog box and wait for user input.

        dialog.showAndWait().ifPresent(result -> {
            if (result == ButtonType.OK) {
                try {

                    String name = nameField.getText();
                    String type = typeBox.getValue();
                    double initialBalance = Double.parseDouble(balanceField.getText());

                    if (name.isEmpty() || type == null){
                        showAlert("Error", "Please fill in all fields.");
                        return;
                    }

                    BankAccount newAccount = null;

                    // create account base on type
                    if (type.equals("Savings")){
                        if (initialBalance < 100.00){
                            showAlert("Error", "Savings account requires minimum $100 initial balance");
                        }
                        newAccount = new SavingsAccount(name, initialBalance);
                    }else if (type.equals("Credit")){
                        newAccount = new CreditAccount(name, initialBalance, 1000.0);
                    }else {
                        newAccount = new BankAccount(name, initialBalance);
                    }

                    // update list
                    accounts.add(newAccount);
                    currentAccount = newAccount;

                    updateAccountSelector();
                    refreshAccountDetails();


                } catch (Exception e) {
                    showAlert("Error", e.getMessage());
                }
            }
        });
    }
    private void updateAccountSelector(){
        // clear dropdown
        accountSelector.getItems().clear();

        // loop through all accounts
        for (int i = 0; i < accounts.size(); i++){
            BankAccount account = accounts.get(i);

            String displayText = String.format("#%d - %s - (%s)", account.getAccountNumber(), account.getHolderName(), account.getAccountType());

            // add to dropdown
            accountSelector.getItems().add(displayText);

        }
        if (!accounts.isEmpty()) {

            // select newest account
            accountSelector.setValue(accountSelector.getItems().get(accounts.size() - 1));
        }
    }

    public void refreshAccountDetails(){
        // check if no account selected
        if(currentAccount == null){
            accountDetailsArea.clear();
            transactionHistoryArea.clear();
            return;
        }
        // display account details
        accountDetailsArea.setText(currentAccount.displayAccountDetails());
        
        // get transaction
        ArrayList<Transaction> transactions = currentAccount.getTransactions();

        // build transaction histroy string
        StringBuilder history = new StringBuilder();
        
        for (int i = 0; i < transactions.size(); i++){
            Transaction t = transactions.get(i);

            history.append(t.toString());
            history.append("\n");
        }
        //set transaction history to text area
        transactionHistoryArea.setText(history.toString());
    }
}