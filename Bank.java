// Bank.java
import java.util.ArrayList;

public class Bank {
    private ArrayList<BankAccount> accounts;
    private int nextAccountNumber;

    public Bank() {
        accounts = new ArrayList<>();
        nextAccountNumber = 1001; // starting account number
    }

    // Method to create account
    public BankAccount createAccount(String holderName, String accountType, double initialDeposit) {
        BankAccount newAccount = new BankAccount(nextAccountNumber, holderName, initialDeposit, accountType);
        accounts.add(newAccount);
        nextAccountNumber++; // increment for next account
        return newAccount;
    }

    // Show all accounts (for debugging/testing)
    public void listAccounts() {
        for (BankAccount acc : accounts) {
            System.out.println(acc);
        }
    }
}
// BankAccount.java