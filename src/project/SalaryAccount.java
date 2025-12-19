package project;

public class SalaryAccount extends BankAccount {
    private double monthlySalary;

    public SalaryAccount(int accountNumber, BankAccountType accountType, double monthlySalary) {
        super(accountNumber, accountType);
        setMonthlySalary(monthlySalary);
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    public void setMonthlySalary(double monthlySalary) {
        this.monthlySalary = monthlySalary;
    }
}