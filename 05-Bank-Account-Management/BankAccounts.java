
/*
 * ============================================================
 *          MINI PROJECT 5: BANK ACCOUNT MANAGEMENT SYSTEM
 * ============================================================
 *
 * Description:
 * A menu-driven banking application that allows users to
 * create and manage savings and checking accounts.
 *
 * Features:
 * 1. Create a savings account.
 * 2. Create a checking account.
 * 3. Deposit money into an account.
 * 4. Withdraw money from an account.
 * 5. Display all accounts.
 * 6. Calculate the total balance of all accounts.
 * 7. Add interest to savings accounts.
 *
 * Account Rules:
 * - Savings accounts do not allow overdrafts.
 * - Checking accounts allow an overdraft of up to 100 EUR.
 * - Account numbers correspond to their positions in the list,
 *   starting from 1.
 *
 * Concepts Practiced:
 * - Abstract Classes
 * - Inheritance
 * - Encapsulation
 * - Polymorphism
 * - ArrayList
 * - Method Overriding
 * - instanceof
 * - Constructors
 * - Input Validation
 *
 * ============================================================
 */

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Locale;


// ============================================================
// 1. ABSTRACT BASE CLASS: ACCOUNT
// ============================================================
// This class defines the common properties and behaviours
// shared by all bank accounts.
//
// SavingsAccount and CheckingAccount inherit from this class.
// The canWithdraw() and type() methods must be implemented
// by the child classes.
// ============================================================

abstract class Account {

    private String owner;
    private double balance;

    // Constructor: initializes the account owner and balance.
    public Account(String owner, double initialDeposit) {
        this.owner = owner;
        this.balance = initialDeposit;
    }

    // Returns the account owner's name.
    public String getOwner() {
        return owner;
    }

    // Returns the current account balance.
    public double getBalance() {
        return balance;
    }

    // --------------------------------------------------------
    // DEPOSIT
    // Adds money to the account if the amount is valid.
    // --------------------------------------------------------

    public void deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }

        balance += amount;

        System.out.printf(
            Locale.US,
            "Deposit successful. New balance: %.2f EUR%n",
            balance
        );
    }

    // --------------------------------------------------------
    // WITHDRAW
    // Attempts to withdraw money from the account.
    //
    // The canWithdraw() method checks the withdrawal rules
    // defined by the specific account type.
    // --------------------------------------------------------

    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }

        if (canWithdraw(amount)) {

            balance -= amount;

            System.out.printf(
                Locale.US,
                "Withdrawal successful. New balance: %.2f EUR%n",
                balance
            );

        } else {

            System.out.println(
                "Withdrawal refused. Insufficient available balance."
            );
        }
    }

    // --------------------------------------------------------
    // ABSTRACT METHOD: CAN WITHDRAW
    // Each child class defines its own withdrawal conditions.
    // --------------------------------------------------------

    protected abstract boolean canWithdraw(double amount);

    // Returns the account type.
    public abstract String type();

    // --------------------------------------------------------
    // TO STRING
    // Provides a readable representation of an account.
    // --------------------------------------------------------

    @Override
    public String toString() {

        return String.format(
            Locale.US,
            "Type: %s | Owner: %s | Balance: %.2f EUR",
            type(),
            owner,
            balance
        );
    }
}


// ============================================================
// 2. SAVINGS ACCOUNT CLASS
// ============================================================
// A SavingsAccount inherits from Account.
//
// Rules:
// - Withdrawals cannot exceed the available balance.
// - Interest can be added to the account.
// ============================================================

class SavingsAccount extends Account {

    // Constructor: creates a savings account.
    public SavingsAccount(String owner, double initialDeposit) {
        super(owner, initialDeposit);
    }

    // Savings accounts cannot have a negative balance.
    @Override
    protected boolean canWithdraw(double amount) {

        return getBalance() >= amount;
    }

    // Returns the account type.
    @Override
    public String type() {

        return "Savings Account";
    }

    // --------------------------------------------------------
    // ADD INTEREST
    // Calculates interest using the given percentage rate.
    //
    // Example:
    // Balance = 1000 EUR
    // Rate = 5%
    // Interest = 50 EUR
    // --------------------------------------------------------

    public void addInterest(double rate) {

        if (rate < 0) {
            System.out.println("Interest rate cannot be negative.");
            return;
        }

        double interest = getBalance() * rate / 100;

        deposit(interest);

        System.out.printf(
            Locale.US,
            "Interest added: %.2f EUR (%.2f%%)%n",
            interest,
            rate
        );
    }
}


// ============================================================
// 3. CHECKING ACCOUNT CLASS
// ============================================================
// A CheckingAccount inherits from Account.
//
// Rule:
// - Allows an overdraft of up to 100 EUR.
// - The balance cannot go below -100 EUR.
// ============================================================

class CheckingAccount extends Account {

    private static final double OVERDRAFT_LIMIT = 100.0;

    // Constructor: creates a checking account.
    public CheckingAccount(String owner, double initialDeposit) {
        super(owner, initialDeposit);
    }

    // Allows withdrawal as long as the overdraft limit
    // is not exceeded.
    @Override
    protected boolean canWithdraw(double amount) {

        return getBalance() - amount >= -OVERDRAFT_LIMIT;
    }

    // Returns the account type.
    @Override
    public String type() {

        return "Checking Account";
    }
}


// ============================================================
// 4. MAIN CLASS: BANK ACCOUNTS
// ============================================================

public class BankAccounts {

    // Scanner reads input entered by the user.
    private static final Scanner sc = new Scanner(System.in);

    // ArrayList stores all savings and checking accounts.
    private static final ArrayList<Account> accounts =
        new ArrayList<>();


    // ========================================================
    // INPUT HELPER METHODS
    // These methods validate user input before using it.
    // ========================================================

    // Reads an integer safely.
    private static int readInt(String message) {

        while (true) {

            System.out.print(message);

            try {
                return Integer.parseInt(sc.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    // Reads a decimal number safely.
    private static double readDouble(String message) {

        while (true) {

            System.out.print(message);

            try {
                double value = Double.parseDouble(
                    sc.nextLine().trim()
                );

                if (Double.isFinite(value)) {
                    return value;
                }

                System.out.println("Please enter a valid amount.");

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number.");
            }
        }
    }

    // Reads a non-empty account owner's name.
    private static String readName() {

        while (true) {

            System.out.print("Enter account owner's name: ");

            String name = sc.nextLine().trim();

            if (!name.isEmpty()) {
                return name;
            }

            System.out.println("Name cannot be empty.");
        }
    }


    // ========================================================
    // DISPLAY MENU
    // Shows the available banking operations.
    // ========================================================

    private static void displayMenu() {

        System.out.println("\n======================================");
        System.out.println("       BANK ACCOUNT MANAGEMENT");
        System.out.println("======================================");

        System.out.println("1. Open a Savings Account");
        System.out.println("2. Open a Checking Account");
        System.out.println("3. Deposit Money");
        System.out.println("4. Withdraw Money");
        System.out.println("5. Display All Accounts");
        System.out.println("6. Display Total Balance");
        System.out.println("7. Add Interest to Savings Accounts");
        System.out.println("0. Exit");

        System.out.println("======================================");
    }


    // ========================================================
    // CREATE ACCOUNT
    // Creates either a savings or checking account.
    // ========================================================

    private static void createAccount(boolean isSavings) {

        String owner = readName();

        double initialDeposit = readDouble(
            "Enter initial deposit (EUR): "
        );

        if (initialDeposit < 0) {

            System.out.println(
                "Initial deposit cannot be negative."
            );

            return;
        }

        Account account;

        // Create the appropriate account type.
        if (isSavings) {

            account = new SavingsAccount(owner, initialDeposit);

        } else {

            account = new CheckingAccount(owner, initialDeposit);
        }

        // Store the new account in the ArrayList.
        accounts.add(account);

        // Account number is its position in the list, starting at 1.
        System.out.println("\nAccount created successfully!");

        System.out.println(
            "Account Number: " + accounts.size()
        );

        System.out.println(account);
    }


    // ========================================================
    // DISPLAY ACCOUNT NUMBERS
    // Shows account numbers and owners before a transaction.
    // ========================================================

    private static void displayAccountNumbers() {

        if (accounts.isEmpty()) {

            System.out.println("No accounts are available.");
            return;
        }

        System.out.println("\nAvailable Accounts:");

        for (int i = 0; i < accounts.size(); i++) {

            System.out.println(
                (i + 1) + ". " + accounts.get(i).getOwner()
                + " (" + accounts.get(i).type() + ")"
            );
        }
    }


    // ========================================================
    // GET ACCOUNT
    // Finds an account using its account number.
    // Returns null if the account number is invalid.
    // ========================================================

    private static Account getAccount() {

        displayAccountNumbers();

        if (accounts.isEmpty()) {
            return null;
        }

        int accountNumber = readInt(
            "\nEnter account number: "
        );

        // Account numbers start at 1, but ArrayList indexes
        // start at 0.
        if (accountNumber < 1 ||
            accountNumber > accounts.size()) {

            System.out.println("Invalid account number.");
            return null;
        }

        return accounts.get(accountNumber - 1);
    }


    // ========================================================
    // DEPOSIT MONEY
    // Adds money to the selected account.
    // ========================================================

    private static void depositMoney() {

        Account account = getAccount();

        if (account == null) {
            return;
        }

        double amount = readDouble(
            "Enter deposit amount (EUR): "
        );

        account.deposit(amount);
    }


    // ========================================================
    // WITHDRAW MONEY
    // Withdraws money from the selected account.
    // The account class checks its own withdrawal rules.
    // ========================================================

    private static void withdrawMoney() {

        Account account = getAccount();

        if (account == null) {
            return;
        }

        double amount = readDouble(
            "Enter withdrawal amount (EUR): "
        );

        account.withdraw(amount);
    }


    // ========================================================
    // DISPLAY ALL ACCOUNTS
    // Prints every account using its toString() method.
    // ========================================================

    private static void displayAllAccounts() {

        if (accounts.isEmpty()) {

            System.out.println("No accounts have been created.");
            return;
        }

        System.out.println("\n========== ALL BANK ACCOUNTS ==========");

        for (int i = 0; i < accounts.size(); i++) {

            System.out.println(
                "Account Number: " + (i + 1)
            );

            // Java automatically calls the overridden toString().
            System.out.println(accounts.get(i));

            System.out.println("---------------------------------------");
        }
    }


    // ========================================================
    // DISPLAY TOTAL BALANCE
    // Calculates the sum of all account balances.
    // ========================================================

    private static void displayTotalBalance() {

        double total = 0;

        for (Account account : accounts) {

            total += account.getBalance();
        }

        System.out.printf(
            Locale.US,
            "Total balance across all accounts: %.2f EUR%n",
            total
        );
    }


    // ========================================================
    // ADD INTEREST
    // Adds interest to savings accounts only.
    //
    // instanceof checks whether an Account object is actually
    // a SavingsAccount before calling addInterest().
    // ========================================================

    private static void addInterestToSavings() {

        if (accounts.isEmpty()) {

            System.out.println("No accounts are available.");
            return;
        }

        double rate = readDouble(
            "Enter annual interest rate (%): "
        );

        if (rate < 0) {

            System.out.println(
                "Interest rate cannot be negative."
            );

            return;
        }

        int updatedAccounts = 0;

        // Check every account in the ArrayList.
        for (Account account : accounts) {

            // Apply interest only to savings accounts.
            if (account instanceof SavingsAccount) {

                SavingsAccount savings =
                    (SavingsAccount) account;

                savings.addInterest(rate);

                updatedAccounts++;
            }
        }

        if (updatedAccounts == 0) {

            System.out.println(
                "No savings accounts were found."
            );

        } else {

            System.out.println(
                "Interest applied to " + updatedAccounts
                + " savings account(s)."
            );
        }
    }


    // ========================================================
    // MAIN METHOD
    // Entry point of the application.
    // Runs the menu until the user chooses option 0.
    // ========================================================

    public static void main(String[] args) {

        int choice;

        // The menu repeats until the user selects Exit.
        do {

            displayMenu();

            choice = readInt("Choose an option: ");

            // Execute the selected banking operation.
            switch (choice) {

                case 1:
                    createAccount(true);
                    break;

                case 2:
                    createAccount(false);
                    break;

                case 3:
                    depositMoney();
                    break;

                case 4:
                    withdrawMoney();
                    break;

                case 5:
                    displayAllAccounts();
                    break;

                case 6:
                    displayTotalBalance();
                    break;

                case 7:
                    addInterestToSavings();
                    break;

                case 0:
                    System.out.println(
                        "Thank you for using the banking system!"
                    );
                    break;

                default:
                    System.out.println(
                        "Invalid option. Please choose from 0 to 7."
                    );
            }

        } while (choice != 0);

        // Close the Scanner when the program finishes.
        sc.close();
    }
}
