package project;

public abstract class BankAccount {

    private final int accountNumber;
    private double accountBalance;

    public BankAccount(int accountNumber) {
        this.accountNumber = accountNumber;
        this.accountBalance = 0;
    }

    public void deposit(double amount) {
        this.accountBalance += amount;
    }

    public double withdraw(double amount) {
        accountBalance -= amount;
        return amount;
    }

    public double getBalance() {
        return accountBalance;
    }

    public void transfer(BankAccount targetAccountNumber, double amount) {
        //kontrollera att targetAccountNumber finns
        if (targetAccountNumber != null) {
            System.out.println("kontot hittades inte");
        } else {
            this.accountBalance -= amount;
            targetAccountNumber.accountBalance += amount;
        }
    }

    public int getAccountNumber() {
        return accountNumber;
    }
}
