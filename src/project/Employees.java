package project;

public class Employees extends User {

    private String position;

    public Employees(String name,
                     String streetAddress,
                     int postalNr,
                     String city,
                     int personNr,
                     String username,
                     String password) {

        super(name, streetAddress, postalNr, city, personNr, username, password);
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
                getUsername() + ";" +
                getPassword() + ";" ;
    }
}