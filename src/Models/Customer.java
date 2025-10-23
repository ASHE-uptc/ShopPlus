package Models;
import Models.*;

/**
 * This is the Customer SubClass, that inherits the methods and attributes of the class User
 * 
 * 
 * 
 */

public class Customer extends User{
    private int cus_id;

    public Customer(String user_name, String user_email, String user_password, int cus_id) {
        super(user_name, user_email, user_password);
        this.cus_id = cus_id;
    }

    public int getCus_id() {
        return cus_id;
    }

    public void setCus_id(int cus_id) {
        this.cus_id = cus_id;
    }

    

    @Override
    public String toString() {
        return "\nType: Customer \nId: " + getCus_id() + "\nUsername: " + getUser_name() + "\nEmail: "
                + getUser_email() + "Password: " + getUser_password() + "\n______________";
    }

    public void makePurchase(){
    }

    public void consultOrder(){

    }

    public String customerToCSV(){
        Customer customer=new Customer(User_name, User_email, User_password, cus_id);
        return String.join(",",
        "Customer",                              //Type: Deposit
        String.valueOf(customer.getCus_id()),
        customer.getUser_email(),
        customer.getUser_name(),
        customer.getUser_password());
    }
}
