package project;

import java.io.Serializable;

public class SalaryAccount extends BankAccount implements Serializable {
    private double monthlySalary;

    public SalaryAccount(User user, int accountNumber, BankAccountType accountType, double monthlySalary) {
        super(user, accountNumber, accountType);
        setMonthlySalary(monthlySalary);
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    public void setMonthlySalary(double monthlySalary) {
        this.monthlySalary = monthlySalary;
    }
}