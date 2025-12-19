package project;

import java.io.*;
import java.util.ArrayList;

public class FileHandler implements Serializable {

    private final static String userAccountFactoryFile = "src/project/usersFile";


    FileHandler() {
    }

    public static void writeToFile(ArrayList<User> accounts) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(userAccountFactoryFile))) {
            oos.writeObject(accounts);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static ArrayList<User> readFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(userAccountFactoryFile))) {
            Object obj = ois.readObject();
            if (obj != null) {
                return (ArrayList<User>) obj;
            } else {
                System.out.println("No users file found");
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return null;
    }
}