package project;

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

    public void createAccount(BankAccountType accountType) {
        int accountNo = random.nextInt(100000, 999999);

        switch (accountType) {
            case SALARY_ACCOUNT -> {
                System.out.println("Monthly salary amount?: ");
                double monthlySalary = sc.nextDouble();
                bankAccounts.add(new SalaryAccount(accountNo, BankAccountType.SALARY_ACCOUNT, monthlySalary));
                System.out.println("Created Salary BankAccountType: " + accountNo + " with monthly salary " + monthlySalary + "\n");
            }
            case SAVING_ACCOUNT -> {
                System.out.println("Interest rate in %?: ");
                double interestRate = sc.nextDouble();
                bankAccounts.add(new SavingsAccount(accountNo, BankAccountType.SAVING_ACCOUNT, interestRate));
                System.out.println("Created Savings BankAccountType: " + accountNo + " with interest rate: " + interestRate + "\n");
                System.out.println();
            }
            case DEBIT_ACCOUNT -> {
                System.out.println("Withdrawal charge?: ");
                double charge = sc.nextDouble();
                bankAccounts.add(new DebitAccount(accountNo, BankAccountType.DEBIT_ACCOUNT, charge));
                System.out.println("Created Debit BankAccountType: " + accountNo + ", withdrawal charge: " + charge + "\n");
            }
        }
    }

    public void deleteAccount(BankAccountType accountType) {
        for(BankAccount bankAccount : bankAccounts) {
            switch (accountType) {
                case BankAccountType.SALARY_ACCOUNT ->
                        System.out.println(BankAccountType.SALARY_ACCOUNT.account + ": " + bankAccount.getAccountNumber() + " deleted!");
                case BankAccountType.SAVING_ACCOUNT ->
                        System.out.println(BankAccountType.SAVING_ACCOUNT.account + ": " + bankAccount.getAccountNumber() + " deleted!");
                case BankAccountType.DEBIT_ACCOUNT ->
                        System.out.println(BankAccountType.DEBIT_ACCOUNT.account + ": " + bankAccount.getAccountNumber() + " deleted!");
            }
        }
    }
}