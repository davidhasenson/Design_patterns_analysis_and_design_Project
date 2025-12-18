package project;

public class DebitAccount extends BankAccount{

    private double charge;

    public DebitAccount(int accountNumber) {
        super(accountNumber);
    }

    public DebitAccount(int accountNumber, double charge) {
        super(accountNumber);
        this.charge = charge;
    }

    public double getCharge() {
        return charge;
    }

    public void setCharge(double charge) {
        this.charge = charge;
    }
}
