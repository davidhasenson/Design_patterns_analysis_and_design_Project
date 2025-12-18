package project;

import java.io.*;
import java.util.ArrayList;

public class FileHandler implements Serializable {

    private final static String usersFile = "src/project/usersFile";


    FileHandler() {
    }

    public static void writeToFile(ArrayList <User> bankAccounts) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(usersFile))) {
            oos.writeObject(bankAccounts);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static ArrayList<User> readFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(usersFile))) {
        return (ArrayList<User>) ois.readObject();
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
