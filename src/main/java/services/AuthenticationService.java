package services;

import java.util.HashMap;
import java.util.Map;

public class AuthenticationService {
    // Simple map to store email-password pairs
    private static final Map<String, String> userPasswords = new HashMap<>();
    // Map to store email-role pairs
    private static final Map<String, String> userRoles = new HashMap<>();
    
    // Add some test users
    static {
        // Admin user
        userPasswords.put("admin@campus.com", "admin123");
        userRoles.put("admin@campus.com", "ADMIN");
        
        // Instructor user
        userPasswords.put("instructor@campus.com", "instructor123");
        userRoles.put("instructor@campus.com", "INSTRUCTOR");
        
        // Student user
        userPasswords.put("student@campus.com", "student123");
        userRoles.put("student@campus.com", "STUDENT");
    }
    
    // Check if login is valid
    public static boolean checkLogin(String email, String password) {
        String storedPassword = userPasswords.get(email);
        return storedPassword != null && storedPassword.equals(password);
    }
    
    // Get user's role
    public static String getRole(String email) {
        return userRoles.get(email);
    }
    
    // Add new user
    public static void addUser(String email, String password, String role) {
        userPasswords.put(email, password);
        userRoles.put(email, role);
    }
    
    // Check if email already exists
    public static boolean isEmailExists(String email) {
        return userPasswords.containsKey(email);
    }
} 