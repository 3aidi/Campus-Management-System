package entities.people;

import java.io.Serializable;

import utils.PasswordUtils;

public abstract class User implements Serializable {
    
    private String email;
    private String password;
    

    public User(String email, String password) {
        this.email = email;
        setPassword(password);
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    /**
     * Stores the password as a salted PBKDF2 hash, never as plain text.
     */
    public void setPassword(String password) {
        this.password = PasswordUtils.hash(password);
    }

    /**
     * Checks a plain text password against the stored hash.
     */
    public boolean verifyPassword(String rawPassword) {
        return PasswordUtils.verify(rawPassword, this.password);
    }

    public abstract void viewProfile();
}
