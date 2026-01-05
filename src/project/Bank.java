package project;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class Bank {
    private int personNr;
    private Scanner sc;
    private User user;
    private UserAccountFactory userAccountFactory;
    private BankAccountFactory bankAccountFactory;

    private final static String userAccountFile = "src/project/usersFile.ser";
    private static File file = new File(userAccountFile);

    private final static String bankAccountsFile = "src/project/bankAccountsFile.ser";
    private static File file1 = new File(bankAccountsFile);

    public Bank() {
        sc = new Scanner(System.in);
        userAccountFactory = UserAccountFactory.getInstance();
        bankAccountFactory = BankAccountFactory.getInstance();

        startUp();
        mainLoop();
    }

    private void startUp() {
        ArrayList<User> accounts = (ArrayList<User>) FileHandler.readFromFile(file);

        if (accounts != null) {
            userAccountFactory.setAccounts(accounts);
            System.out.println("User accounts file loaded.");
        } else {
            System.out.println("No users file found.");
        }

        ArrayList<BankAccount> bankAccounts = (ArrayList<BankAccount>) FileHandler.readFromFile(file1);
        if (bankAccounts != null) {
            bankAccountFactory.setAccounts(bankAccounts);
            System.out.println("Bank accounts file loaded.");
        } else {
            System.out.println("No bank file found.");
        }

        // Skapa bootstrap-employee om ingen finns
        if (!userAccountFactory.hasAnyEmployee()) {
            userAccountFactory.createInitialEmployee(file);
        }
    }

    private void mainLoop() {
        boolean loop = true;

        while (true) {
            System.out.println("Vill du: " +
                    "\n1: Logga in " +
                    "\n2: Skapa ett användarkonto?" +
                    "\n3: Avsluta systemet");

            switch (sc.nextInt()) {
                case 1 -> login();
                case 2 -> createUserAccount();
                case 3 -> shutDownSystem();
            }

            if (user instanceof Customer) {
                customerMenu();
            }
            if (user instanceof Employee) {
                employeeMenu();


            } else if (user instanceof Employee) {
                employeeMenu();
            }
        }
    }

    private void customerMenu() {
        boolean loop = true;
        while (loop) {
            System.out.println("\nVad vill du göra? " +
                    "\n1: Skapa ett bankkonto." + // TODO - Gerald
                    "\n2: Ta bort ett bankkonto" + // TODO - Gerald
                    "\n3: Visa alla bankkonton" +
                    "\n4: Sätta in pengar" +
                    "\n5: Ta ut pengar" +
                    "\n6: Föra över pengar" +
                    "\n7: Logga ut");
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
                    user = null;
                    loop = false;
                    break;
            }
        }
    }

    private void employeeMenu() {
        boolean loop = true;
        while (loop) {
            System.out.println("\nVad vill du göra? \n1: Skapa nytt Employee konto \n2: Skriv ut hur många kunder som finns \n3: Logga ut");
            switch (sc.nextInt()) {
                case 1 -> {
                    userAccountFactory.createEmployeeAccount();
//                    FileHandler.writeToFile(userAccountFactory.getAccounts(), file);
                }
                case 2 -> {
                    System.out.println(userAccountFactory.getNumberOfCustomers());
                }
                case 3 -> {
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
//        FileHandler.writeToFile(userAccountFactory.getAccounts(), file);
    }

    private void shutDownSystem() {
        if (FileHandler.writeToFile(userAccountFactory.getAccounts(), file)) {
            System.out.println("Användarkonton sparade.");
        } else {
            System.out.println("Misslyckades med att spara filen.");
        }

        System.out.println(bankAccountFactory.getBankAccounts().size());

        if (FileHandler.writeToFile(bankAccountFactory.getBankAccounts(), file1)) {
            System.out.println("Bankkonton sparade.");
        } else {
            System.out.println("Misslyckades med att spara filen.");
        }
        System.out.println("Avslutar...");
        System.exit(0);
    }
}