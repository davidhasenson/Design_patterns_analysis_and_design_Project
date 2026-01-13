package project;

import java.io.Serializable;

public abstract class BankAccount implements Serializable {
    protected Enum<BankAccountType> accountType;
    protected final int accountNumber;
    protected double accountBalance;
    protected User user;

    public BankAccount(User user, int accountNumber, Enum<BankAccountType> accountType) {
        this.accountNumber = accountNumber;
        this.accountBalance = 0;
        this.accountType = accountType;
        this.user = user;
    }

    public void deposit(double amount) {
        this.accountBalance += amount;
    }

    public double withdraw(double amount) {
        if (amount > accountBalance) {
            System.out.println("Inte tillräckligt med pengar på kontot.");
            return 0;
        }
        accountBalance -= amount;
        return amount;
    }

    public double getBalance() {
        return accountBalance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }
}