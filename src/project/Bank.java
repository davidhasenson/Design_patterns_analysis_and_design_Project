package project;

import java.util.Scanner;

public class Bank {
    private int personNr;

    private Scanner sc;
    private User user;
    private UserAccountFactory userAccountFactory;

    public Bank() {
        userAccountFactory = UserAccountFactory.getInstance();
        System.out.println("Vill du: " +
                "\n1: logga in " +
                "\n2: skapa ett konto?");
        sc = new Scanner(System.in);
        int option = sc.nextInt();
        if (option == 1) {
            login();
        } else if (option == 2) {
            System.out.println("inte implementerat än.");
            createUserAccount();
        }
        //meny med alternativ?
        if (user instanceof Customer) {
            while (true) {
                System.out.println("Vad vill du göra? " +
                        "\n1: skapa ett konto." +
                        "\n2: Ta bort ett konto" +
                        "\n3: visa alla konton" +
                        "\n4: sätta in pengar" +
                        "\n5: ta ut pengar" +
                        "\n6: föra över pengar");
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
                        break;
                    case 3:
                        break;
                    case 4:
                        break;
                    case 5:
                        break;
                    case 6:
                        break;

                }

            }
        }
        if (user instanceof Employee) {
            while (true) {
                System.out.println("Vad vill du göra? " +
                        "\n1: skaoa ett nytt employee konto" +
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

    private void login() {
        try {
            System.out.println("Skriv in personnummer.: ");
            sc = new Scanner(System.in);
            this.personNr = Integer.parseInt(sc.nextLine());
            this.user = userAccountFactory.findByPersonNr(personNr);

        } catch (Exception e) {
            e.getMessage();
        }

    }

    public void createUserAccount() {
        userAccountFactory.createCustomerAccount();
    }

}