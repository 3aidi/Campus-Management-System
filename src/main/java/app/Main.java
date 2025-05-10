package app;

import UI.AdminMenu;
import UI.InstructorMenu;
import UI.StudentMenu;
import utils.InputHandler;

/**
 * Entry point for the Campus Management System application.
 * Provides a login interface for Admins, Instructors, and Students.
 */
public class Main {
    
    public static void main(String[] args) {
        // ------------------ Menu Instances ------------------
        AdminMenu adminMenu = new AdminMenu();
        InstructorMenu instructorMenu = new InstructorMenu();
        StudentMenu studentMenu = new StudentMenu();

        while (true) {
            // ------------------ Main Menu ------------------
            String border = "=".repeat(30);
            System.out.println(border);
            System.out.println("  CAMPUS MANAGEMENT SYSTEM");
            System.out.println(border);
            System.out.println("1. Login");
            System.out.println("2. Exit");

            int choice = InputHandler.getIntInput("Enter your choice: ");

            switch (choice) {
                case 1: {
                    String email = InputHandler.getEmailInput("Email: ");
                    String password = InputHandler.getStringInput("Password: ");

                    // ------------------ Student Login ------------------
                    if (AdminMenu.getStudentsMap().containsKey(email)) {
                        if (AdminMenu.getStudentsMap().get(email).getPassword().equals(password)) {
                            studentMenu.start(AdminMenu.getStudentsMap().get(email));
                        } else {
                            System.out.println("Incorrect password. Try again!");
                        }

                    // ------------------ Instructor Login ------------------
                    } else if (AdminMenu.getInstructorsMap().containsKey(email)) {
                        if (AdminMenu.getInstructorsMap().get(email).getPassword().equals(password)) {
                            instructorMenu.start(AdminMenu.getInstructorsMap().get(email));
                        } else {
                            System.out.println("Incorrect password. Try again!");
                        }

                    // ------------------ Admin Login ------------------
                    } else if (AdminMenu.getAdminsMap().containsKey(email)) {
                        if (AdminMenu.getAdminsMap().get(email).equals(password)) {
                            adminMenu.start();
                        } else {
                            System.out.println("Incorrect password. Try again!");
                        }

                    // ------------------ Email Not Found ------------------
                    } else {
                        System.out.println("Email not found. Try again!");
                    }
                    break;
                }

                case 2: {
                    System.out.println("Exiting...");
                    return;
                }

                default: {
                    System.out.println("Invalid choice. Please try again.");
                }
            }
        }
    }
}
