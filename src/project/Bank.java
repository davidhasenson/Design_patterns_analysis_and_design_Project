package project;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class Bank {
    private int personNr;

    private Scanner sc;
    private User user;
    private UserAccountFactory userAccountFactory;
    private final static String userAccountFile = "src/project/usersFile.ser";
    private static File file = new File(userAccountFile);

    public Bank() {
        startUp();
        boolean loop = true;
        while (true) {
            System.out.println("Vill du: " +
                    "\n1: Logga in " +
                    "\n2: Skapa ett konto?" +
                    "\n3: Avsluta systemet");

            switch (sc.nextInt()) {
                case 1:
                    login();
                    break;
                case 2:
                    createUserAccount();
                    break;
                case 3:
                    shutDownSystem();
                    break;
            }
            //meny med alternativ?
            System.out.println("test");
            if (user instanceof Customer) {
                while (loop) {
                    System.out.println("Vad vill du göra? " +
                            "\n1: Skapa ett bankkonto." + // TODO - Gerald
                            "\n2: Ta bort ett bankkonto" + // TODO - Gerald
                            "\n3: Visa alla bankkonton" +
                            "\n4: Sätta in pengar" +
                            "\n5: Ta ut pengar" +
                            "\n6: Föra över pengar" +
                            "\n7: Logga ut");
                    switch (sc.nextInt()) {
                        case 1:
                            System.out.println("Vilken typ av konto vill du skapa? " +
                                    "\n1: Lönekonto " +
                                    "\n2: Sparkonto" +
                                    "\n3: Debiteringskonto");
                            switch (sc.nextInt()) {
                                case 1:
                                    //skapa konto
                                    break;
                                case 2:
                                    //skapa konto
                                    break;
                                case 3:
                                    //skapa konto
                                    break;
                            }
                            break;
                        case 2:
                            System.out.println("Vilken typ av konto vill du radera? " +
                                    "\n1: Lönekonto " +
                                    "\n2: Sparkonto" +
                                    "\n3: Debiteringskonto");
                            switch (sc.nextInt()) {
                                case 1:
                                    //radera konto
                                    break;
                                case 2:
                                    //radera konto
                                    break;
                                case 3:
                                    //radera konto
                                    break;
                            }
                            break;
                        case 3:
                            // TODO visa alla bankkonton"
                            break;
                        case 4:
                            // TODO sätta in pengar
                            break;
                        case 5:
                            // TODO ta ut pengar
                            break;
                        case 6:
                            // TODO föra över pengar
                            break;
                        case 7:
                            user = null;
                            loop = false;
                            break;
                    }
                }
            }
            if (user instanceof Employee) {
                while (true) {
                    System.out.println("Vad vill du göra? " +
                            "\n1: Skapa ett nytt Employee konto" +
                            "\n2 ");
                    switch (sc.nextInt()) {
                        case 1:
                            userAccountFactory.createEmployeeAccount();
                            break;
                        case 2:
                            break;
                    }
                }
            }
        }

    }

    private void startUp() {
        sc = new Scanner(System.in);
        userAccountFactory = UserAccountFactory.getInstance();
        ArrayList<User> accounts = FileHandler.readFromFile(file);
        if (accounts != null) {
            userAccountFactory.setAccounts(accounts);
            System.out.println("Accounts file found");
        }
        if (accounts == null) {
            System.out.println("No users file found");
        }
    }

    private void shutDownSystem() {
        FileHandler.writeToFile(userAccountFactory.getAccounts(), file);
        System.out.println("konton sparade");
        System.exit(0);
    }

    private void login() {

        System.out.println("Skriv in personnummer: ");
        try {
            User user = userAccountFactory.findByPersonNr(sc.nextInt());
            if (user != null) {
                this.user = user;
                System.out.println("Användare inloggad");
            } else {
                System.out.println("Användaren hittades inte.");
            }
        } catch (Exception e) {
            e.getMessage();
        }

    }

    public void createUserAccount() {
        user = userAccountFactory.createCustomerAccount();
    }
}