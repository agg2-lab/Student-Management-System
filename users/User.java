package users;

/**
 * Abstract base class representing a user in the student management system.
 * Provides common attributes and functionality for Student, Professor, and Admin.
 * 
 * @author Adam Haney
 */
public abstract class User {
    /** The unique identifier for the user */
    protected String id;
    
    /** The full name of the user */
    protected String name;
    
    /** The username used for login */
    protected String username;
    
    /** The password used for login */
    protected String password;

    /**
     * Constructor to initialize a User object.
     * 
     * @param id the unique identifier for the user
     * @param name the full name of the user
     * @param username the username for login
     * @param password the password for login
     */
    public User(String id, String name, String username, String password) {
        this.id = id;
        this.name = name;
        this.username = username;
        this.password = password;
    }

    /**
     * Verifies if the provided username and password match this user's credentials.
     * 
     * @param enteredUsername the username to verify
     * @param enteredPassword the password to verify
     * @return true if credentials match, false otherwise
     */
    public boolean login(String enteredUsername, String enteredPassword) {
        return this.username.equals(enteredUsername) && this.password.equals(enteredPassword);
    }

    /**
     * Gets the user's ID.
     * 
     * @return the user's ID
     */
    public String getId() {
        return id;
    }

    /**
     * Gets the user's name.
     * 
     * @return the user's name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the user's username.
     * 
     * @return the user's username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Gets the user's password.
     * 
     * @return the user's password
     */
    public String getPassword() {
        return password;
    }
}

