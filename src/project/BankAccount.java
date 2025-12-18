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
        if (amount > accountBalance) {
            System.out.println("Insufficient funds");
            return 0;
        }
        accountBalance -= amount;
        return amount;
    }

    private double extracted(double amount) {
        accountBalance -= amount;
        return amount;
    }

    public double getBalance() {
        return accountBalance;
    }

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
