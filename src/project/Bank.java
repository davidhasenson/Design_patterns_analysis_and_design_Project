package project;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class Bank {
    private Scanner sc;
    private User user;
    private final UserAccountFactory userAccountFactory;
    private final BankAccountFactory bankAccountFactory;

    private final static String userAccountFile = "src/project/usersFile.ser";
    private static final File userAccountFileObject = new File(userAccountFile);

    private final static String bankAccountsFile = "src/project/bankAccountsFile.ser";
    private static final File bankAccountsFileObject = new File(bankAccountsFile);

    public Bank() {
        sc = new Scanner(System.in);
        userAccountFactory = UserAccountFactory.getInstance();
        bankAccountFactory = BankAccountFactory.getInstance();
        startUp();
        mainLoop();
    }

    private void startUp() {
        ArrayList<User> accounts = (ArrayList<User>) FileHandler.readFromFile(userAccountFileObject);
        if (accounts != null) {
            userAccountFactory.setAccounts(accounts);
            System.out.println("Användarkontofilen har lästs in");
        } else {
            System.out.println("Ingen användarkontofil hittades.");
        }

        ArrayList<BankAccount> bankAccounts = (ArrayList<BankAccount>) FileHandler.readFromFile(bankAccountsFileObject);
        if (bankAccounts != null) {
            bankAccountFactory.setAccounts(bankAccounts);
            System.out.println("Bankkontofilen har lästs in.");
        } else {
            System.out.println("Ingen bankkontofil hittades.");
        }

        if (!userAccountFactory.hasAnyEmployee())
            userAccountFactory.createInitialEmployee(userAccountFileObject);
    }

    private void mainLoop() {
        while (true) {
            System.out.println("Vill du: " +
                    "\n1: Logga in som anstäld" +
                    "\n2: Skapa ett användarkonto" +
                    "\n3: Stäng av systemet"
            );

            switch (sc.nextInt()) {
                case 1 -> login();
                case 2 -> createUserAccount();
                case 3 -> shutDownSystem();
            }
            if (user instanceof Customer)
                customerMenu();
            if (user instanceof Employee)
                employeeMenu();
        }
    }

    private void customerMenu() {
        boolean loop = true;
        while (loop) {
            System.out.println("\nVad vill du göra? " +
                    "\n1: Skapa ett bankkonto" +
                    "\n2: Ta bort ett bankkonto" +
                    "\n3: Visa alla bankkonton" +
                    "\n4: Sätta in pengar" +
                    "\n5: Ta ut pengar" +
                    "\n6: Föra över pengar" +
                    "\n7: Visa kontaktinformation" +
                    "\n8: Logga ut");
            switch (sc.nextInt()) {
                case 1:
                    System.out.println("\nVilken typ av konto vill du skapa? " +
                            "\n1: Lönekonto " +
                            "\n2: Sparkonto" +
                            "\n3: Debiteringskonto");
                    switch (sc.nextInt()) {
                        case 1:
                            bankAccountFactory.createAccount(this.user, BankAccountType.SALARY_ACCOUNT);
                            break;
                        case 2:
                            bankAccountFactory.createAccount(this.user, BankAccountType.SAVING_ACCOUNT);
                            break;
                        case 3:
                            bankAccountFactory.createAccount(this.user, BankAccountType.DEBIT_ACCOUNT);
                            break;
                    }
                    break;
                case 2:
                    System.out.println("\nVilken typ av konto vill du radera? " +
                            "\n1: Lönekonto " +
                            "\n2: Sparkonto" +
                            "\n3: Debiteringskonto");
                    switch (sc.nextInt()) {
                        case 1:
                            bankAccountFactory.deleteAccount(this.user, BankAccountType.SALARY_ACCOUNT);
                            break;
                        case 2:
                            bankAccountFactory.deleteAccount(this.user, BankAccountType.SAVING_ACCOUNT);
                            break;
                        case 3:
                            bankAccountFactory.deleteAccount(this.user, BankAccountType.DEBIT_ACCOUNT);
                            break;
                    }
                    break;
                case 3:
                    bankAccountFactory.showAllAccount(user);
                    break;
                case 4:
                    bankAccountFactory.handleDeposit(sc, user);
                    break;
                case 5:
                    bankAccountFactory.handleWithdraw(sc, user);
                    break;
                case 6:
                    bankAccountFactory.transferMoney(user);
                    break;
                case 7:
                    contactInformation();
                    break;
                case 8:
                    user = null;
                    loop = false;
                    break;
            }
        }
    }

    private void employeeMenu() {
        boolean loop = true;
        while (loop) {
            System.out.println("\nVad vill du göra? " +
                    "\n1: Skapa nytt Employee konto " +
                    "\n2: Skriv ut hur många kunder som finns " +
                    "\n3: Skriv ut kontaktinformation" +
                    "\n4: Logga ut");
            switch (sc.nextInt()) {
                case 1 -> userAccountFactory.createEmployeeAccount();
                case 2 -> System.out.println(userAccountFactory.getNumberOfCustomers());
                case 3 -> contactInformation();
                case 4 -> {
                    user = null;
                    loop = false;
                }
            }
        }
    }

    private void login() {
        System.out.println("Skriv in personnummer: ");
        int inputPersonNr = sc.nextInt();
        User u = userAccountFactory.findByPersonNr(inputPersonNr);
        if (u != null) {
            user = u;
            System.out.println("Användare inloggad: " + u.getPersonNr());
        } else {
            System.out.println("Användaren hittades inte.");
        }
    }

    public void createUserAccount() {
        user = userAccountFactory.createCustomerAccount();
    }

    private void shutDownSystem() {
        if (FileHandler.writeToFile(userAccountFactory.getAccounts(), userAccountFileObject)) {
            System.out.println("Användarkonton sparade.");
        } else {
            System.out.println("Misslyckades med att spara filen.");
        }

        System.out.println(bankAccountFactory.getBankAccounts().size());

        if (FileHandler.writeToFile(bankAccountFactory.getBankAccounts(), bankAccountsFileObject)) {
            System.out.println("Bankkonton sparade.");
        } else {
            System.out.println("Misslyckades med att spara filen.");
        }
        System.out.println("Avslutar...");
        System.exit(0);
    }

    public void contactInformation(){
        System.out.println("\nTel: xxxxxxxxxxx" +
                "\nE-mail: xxxxxxxxxxxxxxxxx");
    }
}