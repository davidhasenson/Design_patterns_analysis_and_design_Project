package project;

public class SavingsAccount extends BankAccount{

    private double interestRate = 0;

    public SavingsAccount(int accountNumber) {
        super(accountNumber);
    }

    public SavingsAccount(int accountNumber, double interestRate) {
        super(accountNumber);
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }
}
