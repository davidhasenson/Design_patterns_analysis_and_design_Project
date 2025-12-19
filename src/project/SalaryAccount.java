package project;

public class SalaryAccount extends BankAccount {
    private double monthlySalary;

    public SalaryAccount(int accountNumber, double monthlySalary) {
        super(accountNumber);
        setMonthlySalary(monthlySalary);
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    public void setMonthlySalary(double monthlySalary) {
        this.monthlySalary = monthlySalary;
    }
}