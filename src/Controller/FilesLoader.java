package Controller;

/**
 * This is the FilesLoader Class, Load each lines in the productFile.txt and usersFile.txt.
 * 
 * 
 * 
 */

import Models.*;
import java.io.*;
import java.time.LocalDate;
import java.util.*;

public class FilesLoader {

    public static List<Product> LoadProducts(String pathFile) {
        List<Product> FProducts = new ArrayList<>();

        try (BufferedReader buffer_reader = new BufferedReader(new FileReader(pathFile))) {
            String line;

            // Saltar la cabecera si existe
            line = buffer_reader.readLine();
            
            while ((line = buffer_reader.readLine())!= null) {
                String[] values = line.split(",");


                // Extraer campos
                int id=Integer.parseInt(values[0]);
                String name=values[1];
                double price=Double.parseDouble(values[2]);
                int stock=Integer.parseInt(values[3]);
            
                FProducts.add(new Product(id, name, price, stock));
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + pathFile);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error parsing file: " + e.getMessage());
        }

        return FProducts;
    }

    public static List<User> LoadUsers(String pathFile) {
        List<User> FUsers = new ArrayList<>();

        try (BufferedReader buffer_reader = new BufferedReader(new FileReader(pathFile))) {
            String line;

            // Saltar la cabecera si existe
            buffer_reader.readLine();

            while ((line = buffer_reader.readLine())!= null) {
                String[] values = line.split(",");

                // Extraer campos
                String type = values[0].trim();
                int id =Integer.parseInt(values[1].trim());
                String name = values[2].trim();
                String email= values[3].trim();
                String password=values[4].trim();

                

                if (type.equalsIgnoreCase("Customer")) {
                    Customer customer = new Customer(name, email, password, id);
                    FUsers.add(customer);

                } else if (type.equalsIgnoreCase("Administrator")) {
                    Administrator administrator = new Administrator(name, email, password, id);
                    FUsers.add(administrator);

                } else if (type.equalsIgnoreCase("Supplier")) {
                    Supplier supplier = new Supplier(name, email, password, id);
                    FUsers.add(supplier);

                } else {
                    System.out.println("Invalid Type of User " + type);
                }
                
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + pathFile);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error parsing file: " + e.getMessage());
        }

        return FUsers;
    }
}
