package services;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import entities.people.Student;
import entities.people.Instructor;
import entities.people.User;

public class AuthenticationService {
    private static final ArrayList<User> users = new ArrayList<>();
    private static User currentUser = null;
    
    static {
        // Create default admin user
        User admin = new User("admin@system.com", "admin123", "ADMIN") {
            @Override
            public void viewProfile() {
                System.out.println("Admin Profile:");
                System.out.println("Email: " + getEmail());
            }
        };
        users.add(admin);
    }
    
    public static boolean login(String email, String password) {
        if (email == null || password == null) {
            return false;
        }
        currentUser = users.stream()
                .filter(user -> user.getEmail().equals(email) && user.getPassword().equals(password))
                .findFirst()
                .orElse(null);
        return currentUser != null;
    }
    
    public static void logout() {
        currentUser = null;
    }
    
    public static User getCurrentUser() {
        return currentUser;
    }
    
    public static String getCurrentUserRole() {
        return currentUser != null ? currentUser.getRole() : null;
    }
    
    public static boolean addUser(User user) {
        if (user == null || user.getEmail() == null || user.getPassword() == null) {
            return false;
        }
        if (!isEmailExists(user.getEmail())) {
            users.add(user);
            return true;
        }
        return false;
    }
    
    public static boolean isEmailExists(String email) {
        if (email == null) {
            return false;
        }
        return users.stream().anyMatch(user -> user.getEmail().equals(email));
    }

    public static boolean deleteUser(String email) {
        if (email == null) {
            return false;
        }
        int initialSize = users.size();
        users.removeIf(user -> user.getEmail().equals(email));
        return users.size() < initialSize;
    }

    public static List<User> getUsersByRole(String role) {
        if (role == null) {
            return new ArrayList<>();
        }
        return users.stream()
                .filter(user -> user.getRole().equals(role))
                .collect(Collectors.toList());
    }

    public static List<Student> getStudents() {
        return users.stream()
                .filter(user -> user instanceof Student)
                .map(user -> (Student) user)
                .collect(Collectors.toList());
    }

    public static List<Instructor> getInstructors() {
        return users.stream()
                .filter(user -> user instanceof Instructor)
                .map(user -> (Instructor) user)
                .collect(Collectors.toList());
    }

    public static int getTotalUsers() {
        return users.size();
    }

    public static boolean isAdmin() {
        return currentUser != null && "ADMIN".equals(currentUser.getRole());
    }

    public static boolean isLoggedIn() {
        return currentUser != null;
    }
} 