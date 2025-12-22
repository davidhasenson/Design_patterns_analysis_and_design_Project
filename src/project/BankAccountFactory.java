package project;

import javax.swing.*;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class BankAccountFactory {
    private static ArrayList<BankAccount> bankAccounts = new ArrayList<>();

    private static BankAccountFactory instance = new BankAccountFactory();

    public static BankAccountFactory getInstance() {
        return instance;
    }

    private Random random = new Random();
    private Scanner sc = new Scanner(System.in);

    public void createAccount(User user, BankAccountType accountType) {
        int accountNo = random.nextInt(100000, 999999);

        switch (accountType) {
            case SALARY_ACCOUNT -> {
                double monthlySalary = 38000;
                bankAccounts.add(new SalaryAccount(user, accountNo, BankAccountType.SALARY_ACCOUNT, monthlySalary));
                System.out.println("Created Salary Account: " + accountNo +
                        " with monthly salary " + monthlySalary + " for user: " + user.getUserName());
            }
            case SAVING_ACCOUNT -> {
                double interestRate = 5.0;
                bankAccounts.add(new SavingsAccount(user, accountNo, BankAccountType.SAVING_ACCOUNT, interestRate));
                System.out.println("Created Savings Account: " + accountNo +
                        " with interest rate: " + interestRate + " for user: " + user.getUserName());
            }
            case DEBIT_ACCOUNT -> {
                double charge = 0.02;
                bankAccounts.add(new DebitAccount(user, accountNo, BankAccountType.DEBIT_ACCOUNT, charge));
                System.out.println("Created Debit Account: " + accountNo +
                        ", withdrawal charge: " + charge + " for user: " + user.getUserName());
            }
        }
    }

    public void deleteAccount(User user, BankAccountType accountType) {
        boolean foundAccount = false;

        if (bankAccounts.isEmpty()) {
            System.out.println("No accounts are registered!");
            return;
        }
        for (int i = 0; i < bankAccounts.size(); i++) {
            if (bankAccounts.get(i).user.equals(user)) {
                if (bankAccounts.get(i).accountType.equals(accountType)) {
                    System.out.println(accountType + ": " + bankAccounts.get(i).getAccountNumber()
                            + " for customer " + user.getUserName() + " deleted!");
                    bankAccounts.remove(i);
                    foundAccount = true;
                    break;
                }
            }
        }
        if(!foundAccount)
            System.out.println("User name does not have an " + accountType + " account!");
    }

    public void handleDeposit(BankAccount bankAccount, Scanner sc) {

        if (bankAccount == null) {
            System.out.println("Du har inget valt konto ännu");
            return;
        }

        System.out.println("Vilket konto vill du sätta in pengar på?");
        double customerAmount;

        try {
            customerAmount = sc.nextDouble();
        }catch (InputMismatchException e){
            System.out.println("Ogiltig inmatning. Ange ett tal.");
            sc.nextLine();
            return;
        }

        if (customerAmount <= 0) {
            System.out.println("Beloppet måste vara större än 0.");
            return;
        }
        bankAccount.deposit(customerAmount);
        System.out.println(" Saldot på kontot är: " + bankAccount.getBalance() + " kr efter insättning");
    }

    public void handleWithdraw(BankAccount bankAccount, Scanner sc) {

        if (bankAccount == null) {
            System.out.println("Du har inget valt konto ännu");
            return;
        }

        System.out.println("Vilket konto vill du ta ut pengar ifrån?");
        double customerAmount = 0;

        try {
            customerAmount = sc.nextDouble();
        } catch (InputMismatchException e){
            System.out.println("Ogiltig inmatning. Ange ett tal.");
            sc.nextLine();
        }

        if (customerAmount <= 0) {
            System.out.println("Beloppet måste vara större än 0.");
            return;
        }

        double withdrawn = bankAccount.withdraw(customerAmount);

        if (withdrawn == 0) {
            return;
        }

        System.out.println("Uttaget klart: " + withdrawn + " kr.");
        System.out.println(" Saldot på kontot är: " + bankAccount.getBalance() + " kr efter uttag");
    }
}