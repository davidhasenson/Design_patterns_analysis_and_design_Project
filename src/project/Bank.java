package project;

import java.util.ArrayList;
import java.util.Scanner;

public class Bank {
    private int personNr;

    private Scanner sc;
    private User user;
    private UserAccountFactory userAccountFactory;
    private BankAccount  bankAccount;
    private double customerAmount;

    private final static String userAccountFile = "src/project/usersFile.ser";
    private static File file = new File(userAccountFile);
    private BankAccountFactory bankAccountFactory;

    public Bank() {

        sc = new Scanner(System.in);
        userAccountFactory = UserAccountFactory.getInstance();
        bankAccountFactory = BankAccountFactory.getInstance();
        startUp();
        boolean loop = true;

        while (true) {
            System.out.println("Vill du: " +
                    "\n1: Logga in " +
                    "\n2: Skapa ett användar konto?" +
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
                                    bankAccountFactory.createAccount(BankAccountType.SALARY_ACCOUNT);
                                    break;
                                case 2:
                                    bankAccountFactory.createAccount(BankAccountType.SAVING_ACCOUNT);
                                    break;
                                case 3:
                                    bankAccountFactory.createAccount(BankAccountType.DEBIT_ACCOUNT);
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
                                    bankAccountFactory.deleteAccount(BankAccountType.SALARY_ACCOUNT);
                                    break;
                                case 2:
                                    bankAccountFactory.deleteAccount(BankAccountType.SAVING_ACCOUNT);
                                    break;
                                case 3:
                                    bankAccountFactory.deleteAccount(BankAccountType.DEBIT_ACCOUNT);
                                    break;
                            }
                            break;
                        case 3:
                            // TODO visa alla bankkonton"
                            break;

                        case 4:

                            if(bankAccount == null) {
                                System.out.println("Du har inget valt konto ännu");
                                break;
                            }

                            System.out.println("Vilket konto vill du sätta in pengar på?");

                            // TODO val av konto

                            System.out.println("Hur mycket pengar vill du sätta in?");
                            customerAmount = sc.nextDouble();

                            if (customerAmount <= 0) {
                                System.out.println("Beloppet måste vara större än 0.");
                                break;
                            }
                            bankAccount.deposit(customerAmount);

                            System.out.println("Saldot på kontot är: " + bankAccount.getBalance() +
                                    "kr efter insättning");
                            break;

                        case 5:

                            if(bankAccount == null) {
                                System.out.println("Du har inget valt konto ännu");
                                break;
                            }

                            System.out.println("Vilket konto vill du ta ut pengar från?");

                            // TODO val av konto

                            System.out.println("Hur mycket pengar vill du ta ut?");
                            customerAmount = sc.nextDouble();

                            if (customerAmount <= 0) {
                                System.out.println("Beloppet måste vara större än 0.");
                                break;
                            }
                            bankAccount.withdraw(customerAmount);

                            System.out.println("Saldot på kontot är: " + bankAccount.getBalance() +
                                    "kr efter uttag");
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
        bankAccountFactory = BankAccountFactory.getInstance();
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