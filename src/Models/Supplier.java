package Models;

/**
 * This is the Supplier SubClass, that inherits the methods and attributes of the class User
 * 
 * 
 * 
 */

public class Supplier extends User{
    private int Sup_id;

    public Supplier(String user_name, String user_email, String user_password, int sup_id) {
        super(user_name, user_email, user_password);
        Sup_id = sup_id;
    }

    public int getSup_id() {
        return Sup_id;
    }

    public void setSup_id(int sup_id) {
        Sup_id = sup_id;
    }

    @Override
    public String toString() {
        return "Supplier [getSup_id()=" + getSup_id() + ", getUser_name()=" + getUser_name() + ", getUser_email()="
                + getUser_email() + ", getUser_password()=" + getUser_password() + "]";
    }

    public String supplierToCSV(){
        return String.join(",",
        "Supplier",
        String.valueOf(Sup_id),
        getUser_name(),
        getUser_email(),
        getUser_password());
    }
}
