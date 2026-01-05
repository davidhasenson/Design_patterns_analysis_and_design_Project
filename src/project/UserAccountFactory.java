package project;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class UserAccountFactory {
    private static ArrayList<User> accounts = new ArrayList<>();
    private static UserAccountFactory instance = new UserAccountFactory();

    private UserAccountFactory() {
    }

    public static UserAccountFactory getInstance() {
        return instance;
    }

    // Kollar om det finns någon Employee
    public boolean hasAnyEmployee() {
        for (User user : accounts) {
            if (user instanceof Employee) return true;
        }
        return false;
    }

    // Skapar bootstrap-employee
    public void createInitialEmployee(File file) {
        User admin = new Employee(
                "Admin",
                "Bankgatan 1",
                12345,
                "Stockholm",
                111111,
                "admin"
        );
        accounts.add(admin);
        System.out.println("Bootstrap-employee skapad (admin).");
        FileHandler.writeToFile(accounts, file);
    }

    public User createCustomerAccount() {
        Scanner input = new Scanner(System.in);

        System.out.println("\n=== Skapa kundkonto ===");
        String name = readLine(input, "Namn:");
        String streetAdress = readLine(input, "Adress:");
        int postalNr = readInt(input, "Postnummer:");
        String city = readLine(input, "Postort:");
        int personNr = readInt(input, "Personnummer:");
        String userName = readLine(input, "Användarnamn:");

        if (findByPersonNr(personNr) != null) {
            System.out.println("Konto finns redan med personnummer: " + personNr);
            return null;
        }

        User newUser = new Customer(name, streetAdress, postalNr, city, personNr, userName);
        accounts.add(newUser);
        System.out.println("Kundkonto skapat: " + personNr);
        return newUser;
    }

    public User createEmployeeAccount() {
        Scanner input = new Scanner(System.in);

        System.out.println("\n=== Skapa employee-konto ===");
        String name = readLine(input, "Namn:");
        String streetAdress = readLine(input, "Adress:");
        int postalNr = readInt(input, "Postnummer:");
        String city = readLine(input, "Postort:");
        int personNr = readInt(input, "Personnummer:");
        String userName = readLine(input, "Användarnamn:");

        if (findByPersonNr(personNr) != null) {
            System.out.println("Konto finns redan med personnummer: " + personNr);
            return null;
        }

        User newEmployee = new Employee(name, streetAdress, postalNr, city, personNr, userName);
        accounts.add(newEmployee);
        System.out.println("Employee-konto skapat: " + personNr);
        return newEmployee;
    }

    // TODO no usage
    public String deleteAccount(int personNr) {
        for (int i = 0; i < accounts.size(); i++) {
            if (accounts.get(i).getPersonNr() == personNr) {
                accounts.remove(i);
                return "Konto borttaget: " + personNr;
            }
        }
        return "Hittade inget konto med personnummer: " + personNr;
    }

    public User findByPersonNr(int personNr) {
        for (User account : accounts) {
            if (account.getPersonNr() == personNr) return account;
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
                System.out.println("Skriv ett heltal.");
            }
        }
    }

    public ArrayList<User> getAccounts() {
        return accounts;
    }

    public void setAccounts(ArrayList<User> accounts) {
        UserAccountFactory.accounts = accounts;
    }

    public int getNumberOfCustomers() {
        int nrcustomers = 0;
        for (User user : accounts) {
            if (user instanceof Customer) {
                nrcustomers += 1;
            }
        }
        return nrcustomers;
    }
}