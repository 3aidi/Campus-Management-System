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
            System.out.println("2. Exit");
            
            int choice = InputHandler.getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1 -> {
                    // Login process
                    String email = InputHandler.getEmailInput("Email: ");
                    String password = InputHandler.getStringInput("Password: ");
                    
                    if (AuthenticationService.login(email, password)) {
                        String role = AuthenticationService.getCurrentUserRole();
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
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
