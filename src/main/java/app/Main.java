package app;

import UI.AdminMenu;
import utils.InputHandler;
import UI.InstructorMenu;
import UI.StudentMenu;
import services.AuthenticationService;

public class Main {
    public static void main(String[] args) {
        // Create instances of the menus
        AdminMenu adminMenu = new AdminMenu();
        InstructorMenu instructorMenu = new InstructorMenu();
        StudentMenu studentMenu = new StudentMenu();

        while (true) {
            // Show main menu
            String border = "=".repeat(30);
            System.out.println(border);
            System.out.println("  CAMPUS MANAGEMENT SYSTEM");
            System.out.println(border);
            System.out.println("1. Login");
            System.out.println("2. Register New User");
            System.out.println("3. Exit");
            
            int choice = InputHandler.getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1 -> {
                    // Login process
                    String email = InputHandler.getEmailInput("Email: ");
                    String password = InputHandler.getStringInput("Password: ");
                    
                    if (AuthenticationService.checkLogin(email, password)) {
                        String role = AuthenticationService.getRole(email);
                        System.out.println("Welcome! You are logged in as: " + role);
                        
                        switch (role) {
                            case "ADMIN" -> adminMenu.start();
                            case "INSTRUCTOR" -> instructorMenu.start();
                            case "STUDENT" -> studentMenu.start();
                        }
                    } else {
                        System.out.println("Wrong email or password. Try again!");
                    }
                }
                case 2 -> {
                    // Registration process
                    System.out.println("\nRegister New User");
                    System.out.println("1. Admin");
                    System.out.println("2. Instructor");
                    System.out.println("3. Student");
                    
                    int roleChoice = InputHandler.getIntInput("Select role (1-3): ");
                    String role = switch (roleChoice) {
                        case 1 -> "ADMIN";
                        case 2 -> "INSTRUCTOR";
                        case 3 -> "STUDENT";
                        default -> null;
                    };
                    
                    if (role != null) {
                        // Get and validate email
                        String email;
                        while (true) {
                            email = InputHandler.getEmailInput("Enter email: ");
                            if (AuthenticationService.isEmailExists(email)) {
                                System.out.println("This email is already registered. Please use a different email.");
                                continue;
                            }
                            break;
                        }
                        
                        // Get and validate password
                        String password;
                        while (true) {
                            password = InputHandler.getStringInput("Enter password (min 6 characters): ");
                            if (password.length() < 6) {
                                System.out.println("Password must be at least 6 characters long.");
                                continue;
                            }
                            
                            // Confirm password
                            String confirmPassword = InputHandler.getStringInput("Confirm password: ");
                            if (!password.equals(confirmPassword)) {
                                System.out.println("Passwords do not match. Please try again.");
                                continue;
                            }
                            break;
                        }
                        
                        // Add the new user
                        AuthenticationService.addUser(email, password, role);
                        System.out.println("User registered successfully!");
                    } else {
                        System.out.println("Invalid role selection!");
                    }
                }
                case 3 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
