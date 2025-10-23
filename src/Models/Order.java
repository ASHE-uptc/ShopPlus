package Models;
import Models.*;
import java.util.*;
import java.time.*;

/**
 * This is the Order Class, has a List of products, and shows the date of the purchase.
 * 
 * 
 * 
 */

public class Order {
    private User ord_user;
    private List<Product>ord_products=new ArrayList<>();
    private LocalDateTime ord_date;

    public Order(User ord_user, List<Product> ord_products, LocalDateTime ord_date) {
        this.ord_user = ord_user;
        this.ord_products = ord_products;
        this.ord_date = ord_date;
    }

    public User getOrd_user() {
        return ord_user;
    }

    public void setOrd_user(User ord_user) {
        this.ord_user = ord_user;
    }

    public List<Product> getOrd_products() {
        return ord_products;
    }

    public void setOrd_products(List<Product> ord_products) {
        this.ord_products = ord_products;
    }

    public LocalDateTime getOrd_date() {
        return ord_date;
    }

    public void setOrd_date(LocalDateTime ord_date) {
        this.ord_date = ord_date;
    }

   

   

    @Override
    public String toString() {
        return "User: " + ord_user + "\n----Products------\n" + ord_products + "\nDate: " + ord_date+"\n__________--___";
    }

    

    

}
