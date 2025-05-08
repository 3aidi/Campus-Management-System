package app;

import UI.AdminMenu;
import utils.InputHandler;
import UI.InstructorMenu;
import UI.StudentMenu;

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
                case 1 : {
                    String email = InputHandler.getEmailInput("Email: ");
                    String password = InputHandler.getStringInput("Password: ");
                    
                    if (AdminMenu.getStudentsMap().containsKey(email)) {
                            if (AdminMenu.getStudentsMap().get(email).getPassword().equals(password)) {
                                studentMenu.start(AdminMenu.getStudentsMap().get(email));
                            } else {
                                System.out.println("Incorrect password. Try again!");
                            }
                    } else if (AdminMenu.getInstructorsMap().containsKey(email)) {
                            if (AdminMenu.getInstructorsMap().get(email).getPassword().equals(password)) {
                                instructorMenu.start(AdminMenu.getInstructorsMap().get(email));
                            } else {
                                System.out.println("Incorrect password. Try again!");
                            }
                    } else if (AdminMenu.getAdminsMap().containsKey(email)) {
                            if (AdminMenu.getAdminsMap().get(email).equals(password)) {
                                adminMenu.start();
                            } else {
                                System.out.println("Incorrect password. Try again!");
                            }
                    } else {
                        System.out.println("Email not found. Try again!");
                    }
                    break;
                }
                
                case 2 : {
                    System.out.println("Exiting...");
                    return;
                }
                default : System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
