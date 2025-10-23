package Models;

/**
 * This is the Administrator SubClass, that inherits the methods and attributes of the class User
 * 
 * 
 * 
 */

public class Administrator extends User{
    private int Admin_id;

    public Administrator(String user_name, String user_email, String user_password, int admin_id) {
        super(user_name, user_email, user_password);
        Admin_id = admin_id;
    }

    public int getAdmin_id() {
        return Admin_id;
    }

    public void setAdmin_id(int admin_id) {
        Admin_id = admin_id;
    }

    @Override
    public String toString() {
        return "Administrator [getAdmin_id()=" + getAdmin_id() + ", getUser_name()=" + getUser_name()
                + ", getUser_email()=" + getUser_email() + ", getUser_password()=" + getUser_password() + "]";
    }

    public String adminToCSV(){
        return String.join(",",
        "Admin",                              
        String.valueOf(Admin_id),
        getUser_name(),
        getUser_email(),
        getUser_password());
    }
}
