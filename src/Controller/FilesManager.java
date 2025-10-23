package Controller;

/**
 * This is the FilesManager SubClass, that Manage the saving of the users to the usersFile.txt
 * 
 * 
 * 
 */

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import Models.*;

public class FilesManager {

    public static void saveUserToCSV(List<User> users, String filePath) {
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write("type,id,username,email,password\n");

            for (User u : users) {
                if (u instanceof Administrator) {
                    writer.write(((Administrator) u).adminToCSV() + "\n");
                } else if (u instanceof Customer) {
                    writer.write(((Customer) u).customerToCSV()+ "\n");
                } else if (u instanceof Supplier) {
                    writer.write(((Supplier) u).supplierToCSV()+ "\n");
                }
            }

            System.out.println("Users saved to: " + filePath);
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}
