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
            System.out.println("Insufficient funds");
            return 0;
        }
        accountBalance -= amount;
        return amount;
    }

    // TODO No usage
    private double extracted(double amount) {
        accountBalance -= amount;
        return amount;
    }

    public double getBalance() {
        return accountBalance;
    }

    // TODO No usage
    public void transfer(BankAccount targetAccount, double amount) {
        //kontrollera att targetAccountNumber finns
        if (targetAccount == null) {
            System.out.println("kontot hittades inte");
        } else if (amount > accountBalance) {
            System.out.println("Saldot är för lågt");
        } else {
            accountBalance -= amount;
            targetAccount.accountBalance += amount;
            System.out.println("kontot hittades inte");
        }
    }

    public int getAccountNumber() {
        return accountNumber;
    }
}