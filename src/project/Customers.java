package project;

import java.util.ArrayList;
import java.util.List;

public class Customers extends User {
    private List<String> accounts;

    public Customers(String name,
                    String streetAddress,
                    int postalNr,
                    String city,
                    int personNr,
                    String username,
                    String password) {

        super(name, streetAddress, postalNr, city, personNr, username, password);
        this.accounts = new ArrayList<>();
    }

    public void addAccount(String accountNumber) {
        accounts.add(accountNumber);
    }

    public List<String> getAccounts() {
        return accounts;
    }

    @Override
    public String getRole() {
        return "CUSTOMER";
    }

    @Override
    public String toFileString() {
        String acc = String.join(",", accounts);

        return getName() + ";" +
                getStreetAddress() + ";" +
                getPostalNr() + ";" +
                getCity() + ";" +
                getPersonNr() + ";" +
                getUsername() + ";" +
                getPassword() + ";";
// Gör kontolista till text
//              accountString;
    }
}