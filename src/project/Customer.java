package project;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public  class Customer extends User implements Serializable {
    private List<BankAccount> accounts;

    public Customer(String name,
                    String streetAddress,
                    int postalNr,
                    String city,
                    int personNr,
                    String username) {

        super(name, streetAddress, postalNr, city, personNr, username);
        this.accounts = new ArrayList<>();
    }

    public void addAccount(BankAccount accountNumber) {
        accounts.add(accountNumber);
    }

    public List<BankAccount> getAccounts() {
        return accounts;
    }

    @Override
    public String getRole() {
        return "CUSTOMER";
    }

    @Override
    public String toFileString() {
        //String acc = String.join(",", accounts);

        return getName() + ";" +
                getStreetAddress() + ";" +
                getPostalNr() + ";" +
                getCity() + ";" +
                getPersonNr() + ";" +
                getUserName() + ";" ;

// Gör kontolista till text
//              accountString;
    }

}