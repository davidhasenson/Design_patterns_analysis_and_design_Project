package project;

public class SavingsAccount extends BankAccount{

    private double interestRate = 0;

    public SavingsAccount(int accountNumber, Account accountType, double interestRate) {
        super(accountNumber, accountType);
        setInterestRate(interestRate);
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }
}