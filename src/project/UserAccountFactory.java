package project;

import java.util.ArrayList;
import java.util.Scanner;


public class UserAccountFactory {

    private static ArrayList<User> accounts = new ArrayList<>();
    private static UserAccountFactory instance = new UserAccountFactory();

    public UserAccountFactory() {
    }

    public static UserAccountFactory getInstance() {
        return instance;
    }


    public User createCustomerAccount() {
        Scanner input = new Scanner(System.in);

        System.out.println("\n ===Skapa konto===");
        String name = readLine(input, "Namn:");
        String streetAdress = readLine(input, "Adress:");
        int postalNr = readInt(input, "Postnummer:");
        String city = readLine(input, "Postort:");
        int personNr = readInt(input, "Personnummer(siffror):");
        String userName = readLine(input, "Användarnamn: ");

        if (findByPersonNr(personNr) != null) {
            System.out.println("Konto finns redan med personnummer:" + personNr);
            return null;
        }

        User newUser = new Customer(name, streetAdress, postalNr, city, personNr, userName);
        accounts.add(newUser);
        System.out.println("Konto skapat: " + personNr);
        return newUser;
    }

    public User createEmployeeAccount() {
        Scanner input = new Scanner(System.in);

        System.out.println("\n ===Skapa konto===");
        String name = readLine(input, "Namn:");
        String streetAdress = readLine(input, "Adress:");
        int postalNr = readInt(input, "Postnummer:");
        String city = readLine(input, "Postort:");
        int personNr = readInt(input, "Personnummer(siffror):");
        String userName = readLine(input, "Användarnamn: ");

        if (findByPersonNr(personNr) != null) {
            System.out.println("Konto finns redan med personnummer:" + personNr);
            return null;
        }

        User newUser = new Employee(name, streetAdress, postalNr, city, personNr, userName);
        accounts.add(newUser);
        System.out.println("Konto skapat: " + personNr);
        return newUser;
    }

//    public User createAccount() {
//
//        Scanner input = new Scanner(System.in);
//
//        System.out.println("\n ===Skapa konto===");
//        System.out.println("Välj typ:");
//        System.out.println("1) Kund");
//        System.out.println("2) Anställd");
//
//        int type = readInt(input, "Val:");
//
//        String name = readLine(input, "Namn:");
//        String streetAdress = readLine(input, "Adress:");
//        int postalNr = readInt(input, "Postnummer:");
//        String city = readLine(input, "Postort:");
//        int personNr = readInt(input, "Personnummer(siffror):");
//        String userName = readLine(input, "Användarnamn: ");
//
//        if (findByPersonNr(personNr) != null) {
//            System.out.println("Konto finns redan med personnummer:" + personNr);
//            return null;
//        }
//
//        User newUser;
//
//        if (type == 1) {
//            newUser = new Customer(name, streetAdress, postalNr, city, personNr, userName);
//        } else if (type == 2) {
//            newUser = new Employee(name, streetAdress, postalNr, city, personNr, userName);
//        } else {
//            System.out.println("Ogiltigt val. Avbryter.");
//            return null;
//        }
//
//        accounts.add(newUser);
//        System.out.println("Konto skapat: " + personNr);
//        return newUser;
//    }

    public String deleteAccount(int personNr) {

        for (int i = 0; i < accounts.size(); i++) {
            User account = accounts.get(i);
            if (account.getPersonNr() == personNr) {
                accounts.remove(i);
                return "Konto borttaget: " + personNr;
            }
        }
        return "Hittade inget konto med personnummer: " + personNr;
    }

    public User findByPersonNr(int personNr) {
        for (User account : accounts) {
            if (account.getPersonNr() == personNr) {
                return account;
            }
        }
        return null;
    }

    private String readLine(Scanner input, String prompt) {
        System.out.println(prompt);
        String inputLine = input.nextLine();
        while (inputLine.isBlank()) {
            System.out.println(prompt);
            inputLine = input.nextLine();
        }
        return inputLine.trim();
    }

    private int readInt(Scanner input, String prompt) {
        while (true) {
            System.out.println(prompt);
            String inputLine = input.nextLine();

            try {
                return Integer.parseInt(inputLine);
            } catch (NumberFormatException e) {
                System.out.println("Skriv ett hel tal.");
            }
        }
    }

    public ArrayList<User> getAccounts() {
        return accounts;
    }

    public void setAccounts(ArrayList<User> accounts) {
        this.accounts = accounts;
    }

}
