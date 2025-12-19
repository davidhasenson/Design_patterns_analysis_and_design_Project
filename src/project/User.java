package project;

import java.io.Serializable;

public abstract class User implements Serializable {
    private String name;
    private String streetAddress;
    private int postalNr;
    private String city;
    private int personNr;
    private String userName;

    public User (String name,
                 String streetAddress,
                 int postalNr,
                 String city,
                 int personNr,
                 String userName) {

        this.name = name;
        this.streetAddress = streetAddress;
        this.postalNr = postalNr;
        this.city = city;
        this.personNr = personNr;
        this.userName = userName;
    }

    public String getName() {
        return name;
    }

    public String getStreetAddress() {
        return streetAddress;
    }

    public int getPostalNr() {
        return postalNr;
    }

    public String getCity() {
        return city;
    }

    public int getPersonNr() {
        return personNr;
    }

    public String getUserName() {
        return userName;
    }

    // För inloggning
    public boolean checkLogin(String username, String password) {
        return this.userName.equals(username);
    }

    // För Bank
    public abstract String getRole();

    // För FileHandler
    public abstract String toFileString();
}