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

    public Bank() {
        sc = new Scanner(System.in);
        userAccountFactory = UserAccountFactory.getInstance();
        bankAccountFactory = BankAccountFactory.getInstance();

        startUp();
        mainLoop();
    }

    private void startUp() {
        ArrayList<User> accounts = FileHandler.readFromFile(file);
        if (accounts != null) {
            userAccountFactory.setAccounts(accounts);
            System.out.println("Accounts file loaded.");
        } else {
            System.out.println("No users file found.");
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
            } else if (user instanceof Employee) {
                employeeMenu();
            }
        }
    }

    private void customerMenu() {
        boolean loop = true;
        while (loop) {
            System.out.println("Vad vill du göra? \n1: Skapa bankkonto \n2: Ta bort bankkonto \n3: Visa alla bankkonton \n4: Logga ut");
            switch (sc.nextInt()) {
                case 1 -> System.out.println("Skapa bankkonto...");
                case 4 -> {
                    user = null;
                    loop = false;
                }
            }
        }
    }

    private void employeeMenu() {
        boolean loop = true;
        while (loop) {
            System.out.println("Vad vill du göra? \n1: Skapa nytt Employee konto \n2: Logga ut");
            switch (sc.nextInt()) {
                case 1 -> {
                    userAccountFactory.createEmployeeAccount();
                    FileHandler.writeToFile(userAccountFactory.getAccounts(), file);
                }
                case 2 -> {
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
        FileHandler.writeToFile(userAccountFactory.getAccounts(), file);
    }

    private void shutDownSystem() {
        FileHandler.writeToFile(userAccountFactory.getAccounts(), file);
        System.out.println("Konton sparade. Avslutar...");
        System.exit(0);
    }
}