package Models;

/**
 * This is the Product Class, each product has an id, name, price, stock.
 * 
 * 
 * 
 */
public class Product {
    private int pro_id;
    private String pro_name;
    private double pro_price;
    private int pro_stock;

    public Product(int pro_id, String pro_name, double pro_price, int pro_stock) {
        this.pro_id = pro_id;
        this.pro_name = pro_name;
        this.pro_price = pro_price;
        this.pro_stock = pro_stock;
    }

    public int getPro_id() {
        return pro_id;
    }

    public void setPro_id(int pro_id) {
        this.pro_id = pro_id;
    }

    public String getPro_name() {
        return pro_name;
    }

    public void setPro_name(String pro_name) {
        this.pro_name = pro_name;
    }

    public double getPro_price() {
        return pro_price;
    }

    public void setPro_price(double pro_price) {
        this.pro_price = pro_price;
    }

    public int getPro_stock() {
        return pro_stock;
    }

    public void setPro_stock(int pro_stock) {
        this.pro_stock = pro_stock;
    }

    @Override
    public String toString() {
        return "\nProduct \nId:" + pro_id + "\nName: " + pro_name + "\nPrice: " + pro_price + "\nStock: "
                + pro_stock + "\n______________________";
    }

    

    

    

    

    

    

    

}
