package project;

import java.io.Serializable;

public class Employee extends User implements Serializable {

    private String position;

    public Employee(String name,
                    String streetAddress,
                    int postalNr,
                    String city,
                    int personNr,
                    String username) {

        super(name, streetAddress, postalNr, city, personNr, username);
    }

    @Override
    public String getRole() {
        return "EMPLOYEE";
    }

    @Override
    public String toFileString() {
        return getName() + ";" +
                getStreetAddress() + ";" +
                getPostalNr() + ";" +
                getCity() + ";" +
                getPersonNr() + ";" +
                getUserName() + ";";
    }
}