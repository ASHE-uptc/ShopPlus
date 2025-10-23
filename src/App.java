import java.util.*;
import java.io.FileWriter;
import java.io.IOException;
import java.time.*;
import Exceptions.*;
import View.*;
import Models.*;
import Controller.*;

/**
 * Main application class for the Shop Plus system.
 * <p>
 * This program simulates a simple e-commerce system with three types of users:
 * <ul>
 *     <li><b>Administrator:</b> Can create new users and add new products.</li>
 *     <li><b>Customer:</b> Can view products, create orders, and see order history.</li>
 *     <li><b>Supplier:</b> Can register new inventory and confirm deliveries.</li>
 * </ul>
 * The system loads initial data from text files and allows users to modify them interactively.
 * </p>
 *
 * @author Axel
 * @version 1.0
 */
public class App {

    /**
     * Entry point for the Shop Plus system.
     *
     * @param args Command-line arguments (not used).
     * @throws Exception If an unexpected error occurs during execution.
     */
    public static void main(String[] args) throws Exception {
        // ------------------- LOAD FILES --------------------------
        List<User> users = FilesLoader.LoadUsers("src/usersFile.txt");
        List<Product> products = FilesLoader.LoadProducts("src/productsFile.txt");
        List<Order> orders = new ArrayList<>();

        Scanner ent = new Scanner(System.in);

        // ------------------- MENUS --------------------------
        LoginMenu loginMenu = new LoginMenu();
        AdminMenu adminMenu = new AdminMenu();
        CustomerMenu customerMenu = new CustomerMenu();
        SupplierMenu supplierMenu = new SupplierMenu();

        boolean exit = false;
        boolean loggedIn = false;
        User selected_User = null;

        // ------------------- LOGIN MENU --------------------------
        while (!loggedIn) {
            try {
                loginMenu.askUsername();
                String username = ent.nextLine().trim();
                loginMenu.askPassword();
                String password = ent.nextLine().trim();

                selected_User = null;

                for (User u : users) {
                    if (u.getUser_name().equals(username) && u.getUser_password().equals(password)) {
                        selected_User = u;
                        break;
                    }
                }

                if (selected_User == null) {
                    throw new InvalidUserException("Invalid User or Password");
                } else {
                    loggedIn = true;
                    System.out.println("Access Granted! Welcome: " + selected_User.getUser_name());
                }

            } catch (InvalidUserException exception) {
                System.out.println("Error: " + exception.getMessage());
            }
        }

        // ------------------- MAIN LOOP --------------------------
        exit = false;
        while (!exit) {

            // ===== CUSTOMER MENU =====
            if (selected_User instanceof Customer) {
                boolean customerExit = false;
                Customer currentCustomer = (Customer) selected_User;

                while (!customerExit) {
                    customerMenu.showCustomerMenu();
                    System.out.print("Enter your option: ");

                    if (!ent.hasNextInt()) {
                        System.out.println("Please enter a valid number.");
                        ent.nextLine();
                        continue;
                    }

                    int option = ent.nextInt();
                    ent.nextLine(); // clear buffer

                    switch (option) {
                        case 1:
                            System.out.println("\n--- AVAILABLE PRODUCTS ---");
                            for (Product p : products) {
                                System.out.println("ID: " + p.getPro_id() + " | " + p);
                                System.out.println("----------------------");
                            }
                            break;

                        case 2:
                            System.out.println("\n--- CREATE NEW ORDER ---");
                            List<Product> orderProducts = new ArrayList<>();

                            while (true) {
                                System.out.print("Enter Product ID to add (or 0 to finish): ");
                                int productId = ent.nextInt();
                                ent.nextLine();

                                if (productId == 0) break;

                                Product selectedProduct = null;
                                for (Product p : products) {
                                    if (p.getPro_id() == productId) {
                                        selectedProduct = p;
                                        break;
                                    }
                                }

                                if (selectedProduct != null) {
                                    orderProducts.add(selectedProduct);
                                    System.out.println(selectedProduct.getPro_name() + " added to your order.");
                                } else {
                                    System.out.println("Invalid product ID. Try again.");
                                }
                            }

                            if (!orderProducts.isEmpty()) {
                                Order order = new Order(selected_User, orderProducts, LocalDateTime.now());
                                orders.add(order);
                                System.out.println("Order created successfully!");
                            } else {
                                System.out.println("No products were added to the order.");
                            }
                            break;

                        case 3:
                            System.out.println("\n--- ORDER HISTORY ---");
                            if (orders.isEmpty()) {
                                System.out.println("You have no previous orders.");
                            } else {
                                for (Order o : orders) {
                                    System.out.println(o);
                                    System.out.println("----------------------");
                                }
                            }
                            break;

                        case 4:
                            System.out.println("\nLogging out...");
                            customerExit = true;
                            exit = true;
                            break;

                        default:
                            System.out.println("Please enter a valid option (1-4).");
                            break;
                    }
                }
            }

            // ===== ADMINISTRATOR MENU =====
            else if (selected_User instanceof Administrator) {
                adminMenu.showAdminMenu();
                System.out.print("Choose an option: ");
                int optn = ent.nextInt();
                ent.nextLine(); // consume leftover newline

                switch (optn) {
                    case 1:
                        System.out.println("\n--- CREATE NEW USER ---");
                        System.out.print("Enter user type (Administrator / Customer / Supplier): ");
                        String userType = ent.nextLine().trim();

                        System.out.print("Enter user name: ");
                        String name = ent.nextLine();

                        System.out.print("Enter user email: ");
                        String email = ent.nextLine();

                        System.out.print("Enter user password: ");
                        String password = ent.nextLine();

                        int id = (int) (Math.random() * 10000); // simple random ID

                        try (FileWriter fw = new FileWriter("usersFile.txt", true)) {
                            if (userType.equalsIgnoreCase("Administrator")) {
                                Administrator newAdmin = new Administrator(name, email, password, id);
                                users.add(newAdmin);
                                fw.write("Administrator," + name + "," + email + "," + password + "," + id + "\n");
                            } else if (userType.equalsIgnoreCase("Customer")) {
                                Customer newCustomer = new Customer(name, email, password, id);
                                users.add(newCustomer);
                                fw.write("Customer," + name + "," + email + "," + password + "," + id + "\n");
                            } else if (userType.equalsIgnoreCase("Supplier")) {
                                Supplier newSupplier = new Supplier(name, email, password, id);
                                users.add(newSupplier);
                                fw.write("Supplier," + name + "," + email + "," + password + "," + id + "\n");
                            } else {
                                System.out.println("Invalid user type.");
                            }
                            System.out.println("User created successfully!\n");
                        } catch (IOException e) {
                            System.out.println("Error writing to usersFile.txt: " + e.getMessage());
                        }
                        break;

                    case 2:
                        System.out.println("\n--- ADD NEW PRODUCT ---");
                        System.out.print("Enter product name: ");
                        String prodName = ent.nextLine();

                        System.out.print("Enter product price: ");
                        double price = ent.nextDouble();
                        ent.nextLine();

                        System.out.print("Enter product stock quantity: ");
                        int stock = ent.nextInt();
                        ent.nextLine();

                        int prodId = (int) (Math.random() * 10000);
                        Product newProduct = new Product(prodId, prodName, price, stock);
                        products.add(newProduct);

                        try (FileWriter fw = new FileWriter("productsFile.txt", true)) {
                            fw.write(prodName + "," + price + "," + stock + "," + prodId + "\n");
                            System.out.println("Product added successfully!\n");
                        } catch (IOException e) {
                            System.out.println("Error writing to productsFile.txt: " + e.getMessage());
                        }
                        break;

                    case 3:
                        System.out.println("Logging out...");
                        exit = true;
                        break;

                    default:
                        System.out.println("Please enter a valid option.\n");
                        break;
                }
            }

            // ===== SUPPLIER MENU =====
            else if (selected_User instanceof Supplier) {
                boolean supplierExit = false;

                while (!supplierExit) {
                    supplierMenu.showSupplierMenu();
                    System.out.print("Choose an option: ");
                    int option = ent.nextInt();
                    ent.nextLine(); // consume newline

                    switch (option) {
                        case 1:
                            System.out.println("\n--- REGISTER INVENTORY ---");
                            System.out.print("Enter product name: ");
                            String productName = ent.nextLine();

                            System.out.print("Enter quantity to register: ");
                            int quantity = ent.nextInt();
                            ent.nextLine();

                            System.out.print("Enter price per unit: ");
                            double unitPrice = ent.nextDouble();
                            ent.nextLine();

                            int productId = (int) (Math.random() * 10000);
                            Product newInventory = new Product(productId, productName, unitPrice, quantity);
                            products.add(newInventory);

                            try (FileWriter fw = new FileWriter("productsFile.txt", true)) {
                                fw.write(productName + "," + unitPrice + "," + quantity + "," + productId + "\n");
                                System.out.println("Inventory registered successfully!\n");
                            } catch (IOException e) {
                                System.out.println("Error writing to productsFile.txt: " + e.getMessage());
                            }
                            break;

                        case 2:
                            System.out.println("\n--- CONFIRM DELIVERY ---");
                            System.out.print("Enter product ID to confirm delivery: ");
                            int deliveryId = ent.nextInt();
                            ent.nextLine();

                            boolean found = false;
                            for (Product p : products) {
                                if (p.getPro_id() == deliveryId) {
                                    found = true;
                                    System.out.println("Delivery confirmed for product: " + p.getPro_name());
                                    break;
                                }
                            }
                            if (!found) {
                                System.out.println("No product found with that ID.");
                            }
                            break;

                        case 3:
                            System.out.println("Logging out...");
                            supplierExit = true;
                            exit = true;
                            break;

                        default:
                            System.out.println("Please enter a valid option.\n");
                            break;
                    }
                }
            }

            // ===== UNKNOWN USER TYPE =====
            else {
                System.out.println("Unknown user type. Access denied.");
                exit = true;
            }
        }

        ent.close();
    }
}
