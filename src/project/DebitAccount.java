package project;

public class DebitAccount extends BankAccount{

    private double charge;

    public DebitAccount(int accountNumber, BankAccountType accountType, double charge) {
        super(accountNumber, accountType);
        setCharge(charge);
    }

    public double getCharge() {
        return charge;
    }

    public void setCharge(double charge) {
        this.charge = charge;
    }
}