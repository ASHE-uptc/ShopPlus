package Models;
import Models.*;

/**
 * This is the Father User Class, it's the main model of the other subclasses.
 * 
 * 
 * 
 */

public abstract class User {
    protected String User_name;
    protected String User_email;
    protected String User_password;

    public User(String user_name, String user_email, String user_password) {
        User_name = user_name;
        User_email = user_email;
        User_password = user_password;
    }

    public String getUser_name() {
        return User_name;
    }

    public void setUser_name(String user_name) {
        User_name = user_name;
    }

    public String getUser_email() {
        return User_email;
    }

    public void setUser_email(String user_email) {
        User_email = user_email;
    }

    public String getUser_password() {
        return User_password;
    }

    public void setUser_password(String user_password) {
        User_password = user_password;
    }

    @Override
    public String toString() {
        return "User [User_name=" + User_name + ", User_email=" + User_email + ", User_password=" + User_password + "]";
    }

    public void manageProducts(){}
    public void manageUsers(){}
    

    
   

}
