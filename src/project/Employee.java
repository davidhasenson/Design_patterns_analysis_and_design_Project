package project;

import java.io.Serializable;

public class Employee extends User implements Serializable {
    public Employee(String name,
                    String streetAddress,
                    int postalNr,
                    String city,
                    int personNr,
                    String username) {
        super(name, streetAddress, postalNr, city, personNr, username);
    }
}