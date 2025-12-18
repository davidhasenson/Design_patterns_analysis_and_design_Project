package project;

public abstract class User {
    private String name;
    private String streetAddress;
    private int postalNr;
    private String city;
    private int personNr;
    private String username;
    private String password;

    public User (String name,
                 String streetAddress,
                 int postalNr,
                 String city,
                 int personNr,
                 String username,
                 String password) {

        this.name = name;
        this.streetAddress = streetAddress;
        this.postalNr = postalNr;
        this.city = city;
        this.personNr = personNr;
        this.username = username;
        this.password = password;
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

    public String getUsername() {
        return username;
    }

    protected String getPassword() {
        return password;
    }

    // För inloggning
    public boolean checkLogin(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }

    // För Bank
    public abstract String getRole();

    // För FileHandler
    public abstract String toFileString();
}