package project;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class BankAccountFactory {
    private static ArrayList<BankAccount> accounts = new ArrayList<>();

    private static BankAccountFactory instance = new BankAccountFactory();
    public static BankAccountFactory getInstance() {
        return instance;
    }

    Random random = new Random();
    Scanner sc = new Scanner(System.in);

    public void createAccount(Account accountType) {
        int accountNo = random.nextInt(100000, 999999);

        switch (accountType) {
            case SALARY_ACCOUNT -> {
                System.out.println("Monthly salary amount?: ");
                double monthlySalary = sc.nextDouble();
                accounts.add(new SalaryAccount(accountNo, monthlySalary));
                System.out.println("Created Salary Account: " + accountNo + " with monthly salary " + monthlySalary);
            }
            case SAVING_ACCOUNT -> {
                System.out.println("Interest rate in %?: ");
                double interestRate = sc.nextDouble();
                accounts.add(new SavingsAccount(accountNo, interestRate));
                System.out.println("Created Savings Account: " + accountNo + " with interest rate: " + interestRate);
            }
            case DEBIT_ACCOUNT -> {
                System.out.println("Withdrawal charge?: ");
                double charge = sc.nextDouble();
                accounts.add(new DebitAccount(accountNo, charge));
                System.out.println("Created Debit Account: " + accountNo);
            }
        }
    }

    public void deleteAccount() {
    }
}