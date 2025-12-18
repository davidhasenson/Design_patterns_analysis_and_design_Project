package project;

import java.util.ArrayList;
import java.util.Scanner;


public class UserAccountFactory {

    private final ArrayList<User> accounts = new ArrayList<>();

    public UserAccountFactory() {}

    public User createAccount(){

        Scanner input = new Scanner(System.in);

        System.out.println("\n ===Skapa konto===");
        System.out.println("Välj typ:");
        System.out.println("1) Kund");
        System.out.println("2) Anställd");

        int type = readInt(input, "Val:");

        String name = readLine(input, "Namn:");
        String streetAdress = readLine(input, "Adress:");
        int postalNo = readInt(input, "Postnummmer:");
        String postalPlace = readLine (input, "Postort:");
        int personNr = readInt(input, "Personnummer(siffror):");

        if(findByPersonnr (personNr) != null) {
            System.out.println("Konto finns redan med personnummer:" + personNr);
            return null;
        }

        User newUser;

        if (type == 1) {
            String userName = readLine(input, "Användarnamn: ");
            newUser = new Customers(userName, name, streetAdress, postalNo, postalPlace, personNr);
        }
        else if (type == 2) {
            newUser = new Employee(name, streetAdress, postalNo, postalPlace, personNr);
        }
        else {
            System.out.println("Ogiltigt val. Avbryter.");
            return null;
        }

        accounts.add(newUser);
        System.out.println("Konto skapat: " + personNr);
        return newUser;
    }

    public String deleteAccount(int personNr){

        for (int i = 0; i<accounts.size(); i++){
            User account = accounts.get(i);
            if (account.getPersonNr() == personNr){
                accounts.remove(i);
                return "Konto borttaget: " + personNr;
            }
        }
        return "Hittade inget konto med personnummer: " + personNr;
    }

    private User findByPersonnr(int personNr){
        for (User account : accounts){
            if (account.getPersonnr() == personNr){
                return account;
            }
        }
        return null;
    }

    private String readLine(Scanner input, String prompt) {
        System.out.println(prompt);
        String inputLine = input.nextLine();
        while(inputLine.isBlank()){
            System.out.println(prompt);
            inputLine = input.nextLine();
        }
        return inputLine.trim();
    }

    private int readInt(Scanner input, String prompt) {
        while (true){
            System.out.println(prompt);
            String inputLine = input.nextLine();

            try {
                return Integer.parseInt(inputLine);
            }catch (NumberFormatException e){
                System.out.println("Skriv ett hel tal.");
            }
        }
    }
}
