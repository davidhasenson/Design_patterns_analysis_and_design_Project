package project;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class BankAccountFactory {
    private static ArrayList<BankAccount> bankAccounts = new ArrayList<>();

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
                bankAccounts.add(new SalaryAccount(accountNo, Account.SALARY_ACCOUNT, monthlySalary));
                System.out.println("Created Salary Account: " + accountNo + " with monthly salary " + monthlySalary + "\n");
            }
            case SAVING_ACCOUNT -> {
                System.out.println("Interest rate in %?: ");
                double interestRate = sc.nextDouble();
                bankAccounts.add(new SavingsAccount(accountNo, Account.SAVING_ACCOUNT, interestRate));
                System.out.println("Created Savings Account: " + accountNo + " with interest rate: " + interestRate + "\n");
                System.out.println();
            }
            case DEBIT_ACCOUNT -> {
                System.out.println("Withdrawal charge?: ");
                double charge = sc.nextDouble();
                bankAccounts.add(new DebitAccount(accountNo, Account.DEBIT_ACCOUNT, charge));
                System.out.println("Created Debit Account: " + accountNo + ", withdrawal charge: " + charge + "\n");
            }
        }
    }

    public void deleteAccount(Account accountType) {
        for(BankAccount bankAccount : bankAccounts) {
            switch (accountType) {
                case SALARY_ACCOUNT ->
                        System.out.println("SALARY_ACCOUNT:" + bankAccount.getAccountNumber());
                case SAVING_ACCOUNT ->
                        System.out.println("SAVING_ACCOUNT:" + bankAccount.getAccountNumber());
                case DEBIT_ACCOUNT ->
                        System.out.println("DEBIT_ACCOUNT:" + bankAccount.getAccountNumber());
            }
        }
    }
}