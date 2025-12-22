package project;

public class SavingsAccount extends BankAccount{

    private double interestRate = 0;

    public SavingsAccount(User user, int accountNumber, BankAccountType accountType, double interestRate) {
        super(user, accountNumber, accountType);
        setInterestRate(interestRate);
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }
}