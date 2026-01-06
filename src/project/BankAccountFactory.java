package project;

import javax.swing.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class BankAccountFactory implements Serializable {
    private static ArrayList<BankAccount> bankAccounts = new ArrayList<>();
    private static BankAccountFactory instance = new BankAccountFactory();

    private BankAccountFactory() {
    }

    public static BankAccountFactory getInstance() {
        return instance;
    }

    private Random random = new Random();
    private Scanner sc = new Scanner(System.in);

    private boolean existAccount(int accNumber) {
        for (int i=0; i<bankAccounts.size(); i++) {
            if(bankAccounts.get(i).getAccountNumber() == accNumber)
                return true;
        }
        return false;
    }

    public void createAccount(User user, BankAccountType accountType) {
        int accountNo = random.nextInt(100000, 999999);;

        if(!bankAccounts.isEmpty()) {
            while (true) {
                if (!existAccount(accountNo))
                    break;
                else
                    accountNo = random.nextInt(100000, 999999);
            }
        }

        switch (accountType) {
            case SALARY_ACCOUNT -> {
                double monthlySalary = 38000;
                bankAccounts.add(new SalaryAccount(user, accountNo, BankAccountType.SALARY_ACCOUNT, monthlySalary));
                System.out.println("\nCreated Salary Account: " + accountNo +
                        " with monthly salary " + monthlySalary + " for user: " + user.getUserName());
            }
            case SAVING_ACCOUNT -> {
                double interestRate = 5.0;
                bankAccounts.add(new SavingsAccount(user, accountNo, BankAccountType.SAVING_ACCOUNT, interestRate));
                System.out.println("\nCreated Savings Account: " + accountNo +
                        " with interest rate: " + interestRate + " for user: " + user.getUserName());
            }
            case DEBIT_ACCOUNT -> {
                double charge = 0.02;
                bankAccounts.add(new DebitAccount(user, accountNo, BankAccountType.DEBIT_ACCOUNT, charge));
                System.out.println("\nCreated Debit Account: " + accountNo +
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
                    System.out.println("\n" + accountType + ":" + bankAccounts.get(i).getAccountNumber()
                            + " for customer " + user.getUserName() + " deleted!");
                    bankAccounts.remove(i);
                    foundAccount = true;
                    break;
                }
            }
        }
        if (!foundAccount)
            System.out.println("User name does not have an " + accountType + " account!");
    }


    public void showAllAccount(User user) {
        if (bankAccounts.isEmpty()) {
            System.out.println("No accounts are registered!");
            return;
        }
        for (int i = 0; i < bankAccounts.size(); i++) {
            if (bankAccounts.get(i).user.getPersonNr() == (user.getPersonNr())) {
                System.out.println(bankAccounts.get(i).accountType + ": " + bankAccounts.get(i).getAccountNumber()
                        + " customer: " + user.getUserName() + ", balance: " + bankAccounts.get(i).getBalance());
            }
        }
    }

    public void handleDeposit(Scanner sc, User user) {
        showAllAccount(user);
        boolean foundAccount = false;

        System.out.println("Vilket konto vill du sätta in pengar på?");
        int accountNr;

        try {
            accountNr = sc.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Ogiltig inmatning. Ange ett konto.");
            sc.nextLine();
            return;
        }
        BankAccount b = null;
        for (BankAccount ba : bankAccounts) {
            if (accountNr == ba.getAccountNumber()) {
                b = ba;
                foundAccount = true;
                break;
            }
        }

        if (!foundAccount) {
            System.out.println("User name does not have an " + accountNr + " account!");
            return;
        }

        double customerAmount;
        System.out.println("Hur mycket vill du sätta in?");
        try {
            customerAmount = sc.nextDouble();
        } catch (InputMismatchException e) {
            System.out.println("Ogiltig inmatning. Ange ett tal.");
            sc.nextLine();
            return;
        }

        if (customerAmount <= 0) {
            System.out.println("Beloppet måste vara större än 0.");
            return;
        }
        b.deposit(customerAmount);
        System.out.println(" Saldot på kontot är: " + b.getBalance() + " kr efter insättning");
    }

    public void handleWithdraw(Scanner sc, User user) {

        showAllAccount(user);
        boolean foundAccount = false;

        System.out.println("Vilket konto vill du ta ut pengar ifrån?");
        int accountNr;

        try {
            accountNr = sc.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Ogiltig inmatning. Ange ett konto.");
            sc.nextLine();
            return;
        }
        BankAccount b = null;
        for (BankAccount ba : bankAccounts) {
            if (accountNr == ba.getAccountNumber()) {
                b = ba;
                foundAccount = true;
                break;
            }
        }

        if (!foundAccount) {
            System.out.println("User name does not have an " + accountNr + " account!");
            return;
        }

        double customerAmount;
        System.out.println("Hur mycket vill du ta ut?");
        try {
            customerAmount = sc.nextDouble();
        } catch (InputMismatchException e) {
            System.out.println("Ogiltig inmatning. Ange ett tal.");
            sc.nextLine();
            return;
        }

        if (customerAmount <= 0) {
            System.out.println("Beloppet måste vara större än 0.");
            return;
        }

        double withdrawn = b.withdraw(customerAmount);

        if (withdrawn == 0)
            return;

        System.out.println("Uttaget klart: " + withdrawn + " kr.");
        System.out.println(" Saldot på kontot är: " + b.getBalance() + " kr efter uttag");
    }

    public void transferMoney(User user) {
        showAllAccount(user);
        boolean foundAccount = false;

        System.out.println("Vilket konto vill du överföra pengar från?");
        int accountNrOut;

        try {
            accountNrOut = sc.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Ogiltig inmatning. Ange ett konto.");
            sc.nextLine();
            return;
        }
        BankAccount baOut = null;
        for (BankAccount ba : bankAccounts) {
            if (accountNrOut == ba.getAccountNumber()) {
                baOut = ba;
                foundAccount = true;
                break;
            }
        }

        if (!foundAccount) {
            System.out.println("User name does not have an " + accountNrOut + " account!");
            return;
        }

        System.out.println("Vilket konto vill du sätta in pengar på?");
        int accountNrIn;
        foundAccount = false;

        try {
            accountNrIn = sc.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Ogiltig inmatning. Ange ett konto.");
            sc.nextLine();
            return;
        }
        BankAccount baIn = null;
        for (BankAccount ba : bankAccounts) {
            if (accountNrIn == ba.getAccountNumber()) {
                baIn = ba;
                foundAccount = true;
                break;
            }
        }

        if (!foundAccount) {
            System.out.println("User name does not have an " + accountNrIn + " account!");
            return;
        }

        double customerAmount;
        System.out.println("Hur mycket vill du överföra?");
        try {
            customerAmount = sc.nextDouble();
        } catch (InputMismatchException e) {
            System.out.println("Ogiltig inmatning. Ange ett tal.");
            sc.nextLine();
            return;
        }

        if (customerAmount <= 0) {
            System.out.println("Beloppet måste vara större än 0.");
            return;
        }

        if (baOut.getBalance() >= customerAmount) {
            baOut.withdraw(customerAmount);
            baIn.deposit(customerAmount);
            System.out.println("Pengar har överförts.");
        } else {
            System.out.println("Inte tillräckligt med pengar på kontot.");
            return;
        }
    }

    public ArrayList<BankAccount> getBankAccounts() {
        return bankAccounts;
    }

    public void setAccounts(ArrayList<BankAccount> bankAccounts) {
        BankAccountFactory.bankAccounts = bankAccounts;
    }
}