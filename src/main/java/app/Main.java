package app;

import UI.AdminMenu;
import UI.InstructorMenu;
import UI.StudentMenu;
import utils.InputHandler;
import entities.Course;
import entities.campus.Room; 
import entities.people.Instructor;
import entities.people.Student;
import entities.people.User; 

import java.io.*;
import java.util.ArrayList; 
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Entry point for the Campus Management System application.
 * Provides a login interface for Admins, Instructors, and Students.
 */
public class Main {

    private static final String STUDENTS_FILE = "students.dat";
    private static final String INSTRUCTORS_FILE = "instructors.dat";
    private static final String COURSES_FILE = "courses.dat";
    private static final String USERS_FILE = "users.dat";
    private static final String ROOMS_FILE = "rooms.dat";

    public static void main(String[] args) {
        loadData(); // Load data at startup

        // shutdown hook to save data on JVM termination
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("Shutdown hook triggered. Saving data...");
            saveData();
        }));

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
                    saveData(); // Save data on exit
                    return;
                }

                default: {
                    System.out.println("Invalid choice. Please try again.");
                }
            }
        }
    }

    @SuppressWarnings("unchecked")
    private static void loadData() {
        try (ObjectInputStream oisStudents = new ObjectInputStream(new FileInputStream(STUDENTS_FILE))) {
            AdminMenu.setStudentsMap((Map<String, Student>) oisStudents.readObject());
        } catch (FileNotFoundException e) {
            System.out.println("No student data file found. Starting with an empty student list.");
            AdminMenu.setStudentsMap(new HashMap<>());
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading student data: " + e.getMessage());
            AdminMenu.setStudentsMap(new HashMap<>()); // Initialize with empty map on error
        }

        try (ObjectInputStream oisInstructors = new ObjectInputStream(new FileInputStream(INSTRUCTORS_FILE))) {
            AdminMenu.setInstructorsMap((Map<String, Instructor>) oisInstructors.readObject());
        } catch (FileNotFoundException e) {
            System.out.println("No instructor data file found. Starting with an empty instructor list.");
            AdminMenu.setInstructorsMap(new HashMap<>());
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading instructor data: " + e.getMessage());
            AdminMenu.setInstructorsMap(new HashMap<>()); // Initialize with empty map on error
        }

        try (ObjectInputStream oisCourses = new ObjectInputStream(new FileInputStream(COURSES_FILE))) {
            AdminMenu.setCoursesList((List<Course>) oisCourses.readObject());
        } catch (FileNotFoundException e) {
            System.out.println("No course data file found. Starting with an empty course list.");
            AdminMenu.setCoursesList(new ArrayList<>()); // Changed to ArrayList
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading course data: " + e.getMessage());
            AdminMenu.setCoursesList(new ArrayList<>()); // Changed to ArrayList
        }

        try (ObjectInputStream oisUsers = new ObjectInputStream(new FileInputStream(USERS_FILE))) {
            AdminMenu.setUsersMaps((Map<String, User>) oisUsers.readObject());
        } catch (FileNotFoundException e) {
            System.out.println("No user data file found. Starting with an empty user map.");
            AdminMenu.setUsersMaps(new HashMap<>());
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading user data: " + e.getMessage());
            AdminMenu.setUsersMaps(new HashMap<>());
        }

        try (ObjectInputStream oisRooms = new ObjectInputStream(new FileInputStream(ROOMS_FILE))) {
            AdminMenu.setRooms((List<Room>) oisRooms.readObject());
        } catch (FileNotFoundException e) {
            System.out.println("No room data file found. Starting with an empty room list.");
            AdminMenu.setRooms(new ArrayList<>());
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading room data: " + e.getMessage());
            AdminMenu.setRooms(new ArrayList<>());
        }
    }

    private static void saveData() {
        try (ObjectOutputStream oosStudents = new ObjectOutputStream(new FileOutputStream(STUDENTS_FILE))) {
            oosStudents.writeObject(AdminMenu.getStudentsMap());
        } catch (IOException e) {
            System.err.println("Error saving student data: " + e.getMessage());
        }

        try (ObjectOutputStream oosInstructors = new ObjectOutputStream(new FileOutputStream(INSTRUCTORS_FILE))) {
            oosInstructors.writeObject(AdminMenu.getInstructorsMap());
        } catch (IOException e) {
            System.err.println("Error saving instructor data: " + e.getMessage());
        }

        try (ObjectOutputStream oosCourses = new ObjectOutputStream(new FileOutputStream(COURSES_FILE))) {
            oosCourses.writeObject(AdminMenu.getCoursesList());
        } catch (IOException e) {
            System.err.println("Error saving course data: " + e.getMessage());
        }

        try (ObjectOutputStream oosUsers = new ObjectOutputStream(new FileOutputStream(USERS_FILE))) {
            oosUsers.writeObject(AdminMenu.getUsersMaps());
        } catch (IOException e) {
            System.err.println("Error saving user data: " + e.getMessage());
        }

        try (ObjectOutputStream oosRooms = new ObjectOutputStream(new FileOutputStream(ROOMS_FILE))) {
            oosRooms.writeObject(AdminMenu.getRooms());
        } catch (IOException e) {
            System.err.println("Error saving room data: " + e.getMessage());
        }
    }
}
