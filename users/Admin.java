package users;

/**
 * Represents an administrator in the student management system.
 * Extends User and provides administrative functionality.
 * 
 * @author Adam Haney
 */
public class Admin extends User {
    /**
     * Constructor to initialize an Admin object.
     * 
     * @param id the unique admin identifier
     * @param name the admin's full name
     * @param username the admin's username
     * @param password the admin's password
     */
    public Admin(String id, String name, String username, String password) {
        super(id, name, username, password);
    }
}

