package UI;

import utils.InputHandler;
import utils.PasswordUtils;
import entities.Course;
import entities.campus.Room;
import entities.people.*;
import services.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.List;

public class AdminMenu {

    protected static final String BORDER = "=".repeat(50);
    private static final String MENU_BORDER = "=".repeat(30);
    
    private static Map<String, Student> studentsMap = new HashMap<>();
    private static Map<String, Instructor> instructorsMap = new HashMap<>(); 
    private static Map<String, User> usersMap = new HashMap<>(); 
    private static ArrayList<Course> courses = new ArrayList<>(); 
    private static ArrayList<Room> rooms = new ArrayList<>(); 

    private static final Map<String, String> AdminsMap = new HashMap<>();
    static {
        // Admin accounts are read from the VSCMS_ADMINS environment variable so that no
        // credentials live in source control. Format: "email:password,email:password".
        // Each password is hashed on load; the map only ever holds hashes.
        String adminsEnv = System.getenv("VSCMS_ADMINS");
        if (adminsEnv != null && !adminsEnv.isBlank()) {
            for (String entry : adminsEnv.split(",")) {
                String[] parts = entry.split(":", 2);
                if (parts.length == 2 && !parts[0].isBlank() && !parts[1].isEmpty()) {
                    AdminsMap.put(parts[0].trim().toLowerCase(), PasswordUtils.hash(parts[1]));
                }
            }
        }
    }
      
    public void start() {
        while (true) {
            System.out.println(MENU_BORDER);
            System.out.println("  ADMINISTRATOR MENU");
            System.out.println(MENU_BORDER);
            
            System.out.println("User Management:");
            System.out.println("1.  Create Student Account");
            System.out.println("2.  Create Instructor Account");
            System.out.println("3.  Create New Course");
            System.out.println("4.  Add New Room");
            System.out.println("5.  Enroll Student in Course");
            System.out.println("6.  Drop Student from Course");
            System.out.println("7.  Assign Instructor to Course");
            System.out.println("8.  Remove Instructor from Course");

            System.out.println("\nRoom Management:");
            System.out.println("9.  Reserve Room");
            System.out.println("10. Cancel Room Reservation");
            System.out.println("11. View Room Schedule");

            System.out.println("\nNotifications:");
            System.out.println("12. Send Notification to Student");
            System.out.println("13. Send Notifications to Course Students");
            System.out.println("14. Send Notifications to All Users");
            System.out.println("15. Send Email to User");
            System.out.println("16. Send Emails to Course Students");
            System.out.println("17. Send Emails to All Users");
            System.out.println("18. View Platform Statistics");
            System.out.println("19. Logout");

            int choice = InputHandler.getIntInputAsInt("Enter your choice: ");

            switch (choice) {
                case 1 -> createStudentAccount();
                case 2 -> createInstructorAccount();
                case 3 -> addCourse();
                case 4 -> addRoom();
                case 5 -> enrollStudent();
                case 6 -> dropStudent();
                case 7 -> assignInstructor();
                case 8 -> dropInstructor();
                case 9 -> scheduleRoom();
                case 10 -> unreserveRoom();
                case 11 -> viewRoomSchedule();
                case 12 -> sendNotificationToStudentOnThePlatform();
                case 13 -> sendNotificationToCourseStudentsOnThePlatform();
                case 14 -> sendNotificationToAllUsersOnThePlatform();
                case 15 -> sendEmailToUser();
                case 16 -> sendEmailToCourseStudents();
                case 17 -> sendEmailToAllUsers();
                case 18 -> showPlatformStatistics();
                case 19 -> {
                    System.out.println(BORDER);
                    System.out.println("LOGGING OUT");
                    System.out.println(BORDER);
                    return;
                }
                default -> {
                    System.out.println(BORDER);
                    System.out.println("Error: Invalid selection. Please try again.");
                    System.out.println(BORDER);
                }
            }
        }
    }

   // Creates a new student account by gathering input and adding the student to the system.
    private void createStudentAccount() {
        System.out.println(BORDER);
        System.out.println("  CREATE STUDENT ACCOUNT");
        System.out.println(BORDER);
        
        String id = InputHandler.getUniqueIdInput("Enter student ID: ", usersMap).trim();
        String name = InputHandler.getNameInput("Enter student name: ");
        int level = InputHandler.getStudentLevel("Enter student level (1-7): ");
        String email = InputHandler.getUniqueEmailInput("Enter student email: ", usersMap).trim().toLowerCase();
        String password = InputHandler.getStringInput("Enter password : ");
        
        Student student = new Student(id, name, email, password, level);
        studentsMap.put(email, student);
        usersMap.put(email, student);
        System.out.println(BORDER);
        System.out.println("Student account created successfully!");
        System.out.println(BORDER);
        waitForUser();
    }

    // Creates a new instructor account by gathering input and adding the instructor to the system.
    private void createInstructorAccount() {
        System.out.println(BORDER);
        System.out.println("  CREATE INSTRUCTOR ACCOUNT");
        System.out.println(BORDER);
        
        String id = InputHandler.getUniqueIdInput("Enter instructor ID: ", usersMap).trim();
        String name = InputHandler.getNameInput("Enter instructor name: ");
        String email = InputHandler.getUniqueEmailInput("Enter instructor email: ", usersMap).trim().toLowerCase();
        String password = InputHandler.getStringInput("Enter password : ");
  
        Instructor instructor = new Instructor(id, name, email, password);
        instructorsMap.put(email, instructor);
        usersMap.put(email, instructor);
        System.out.println(BORDER);
        System.out.println("Instructor account created successfully!");
        System.out.println(BORDER);
        waitForUser();
    }
    
    // Creates a new course by gathering course details and adding it to the system.
    private void addCourse() {
        System.out.println(BORDER);
        System.out.println("  CREATE NEW COURSE");
        System.out.println(BORDER);
        
        String name = InputHandler.getStringInput("Enter course name: ");
        String code = InputHandler.getUniqueCourseCodeInput("Enter course code: ", courses);
        
        Course course = new Course(code, name);
        courses.add(course);
        System.out.println(BORDER);
        System.out.println("Course successfully added: " + name);
        System.out.println(BORDER);
        waitForUser();
    }

    // Creates a new room by gathering room details and adding it to the system.
    private void addRoom() {
        System.out.println(BORDER);
        System.out.println("  CREATE NEW ROOM");
        System.out.println(BORDER);
        
        String building = InputHandler.getNameInput("Enter building name: ");
        String roomNumber = InputHandler.getIntInputAsString("Enter room number: ");
        int capacity = InputHandler.getCapacity("Enter room capacity: ");
        
        Room room = new Room(capacity, roomNumber, building);
        rooms.add(room);
        System.out.println(BORDER);
        System.out.println("Room successfully added: " + roomNumber + " in " + building);
        System.out.println(BORDER);
        waitForUser();
    }

    // Enrolls a selected student in a selected course using the CourseService.
    protected void enrollStudent() {
        System.out.println(BORDER);
        System.out.println("  ENROLL STUDENT IN COURSE");
        System.out.println(BORDER);
        
        Course course = selectCourse();
        if (course == null) return;
        
        Student student = selectStudent();      
        if (student == null) return;
        
        CourseService.enrolStudent(course, student);
        System.out.println(BORDER);
        waitForUser();
    }

    // Drops a selected student from a selected course using the CourseService.
    protected void dropStudent() {     
        System.out.println(BORDER);
        System.out.println("  DROP STUDENT FROM COURSE");
        System.out.println(BORDER);
        
        Course course = selectCourse();
        if (course == null) return;
        
        Student student = selectStudent(course);   
        if (student == null) return;
        
        CourseService.dropStudent(course, student);
        System.out.println(BORDER);
        waitForUser();
    }

    // Assigns a selected instructor to a selected course using the CourseService.
    private void assignInstructor() {
        Course course = selectCourse();
        if (course == null) return;
        
        Instructor instructor = selectInstructor();   
        if (instructor == null) return;
        
        CourseService.assignInstructor(course, instructor);
        waitForUser();
    }

    // Removes a selected instructor from a selected course using the CourseService.
    private void dropInstructor() {
        Course course = selectCourse();
        if (course == null) return;
        
        CourseService.removeInstructor(course);
        waitForUser();
    }

    // Schedules a room for a selected time slot using the Scheduler service.
    protected void scheduleRoom() {
        Room room = selectRoom();
        if (room == null) return;
        
        String timeSlot = InputHandler.getTimeSlot("Enter time slot (e.g., Mon 9-10): ");
        Scheduler.scheduleRoom(room, timeSlot);
        waitForUser();
    }

    // Unreserves a room for a selected time slot using the Scheduler service.
    protected void unreserveRoom() {
        Room room = selectRoom();      
        if (room == null) return;
        
        String timeSlot = selectTimeSlot(room);
        if (timeSlot == null) return;
        
        Scheduler.unreserveRoom(room, timeSlot);
        waitForUser();
    }

    // Views the schedule for a selected room using the Scheduler service.
    protected void viewRoomSchedule() {
        Room room = selectRoom();
        if (room == null) return;
        
        Scheduler.viewSchedule(room);
        waitForUser();
    }

    // Sends a notification message to a selected student.
    protected void sendNotificationToStudentOnThePlatform() {
        Student student = selectStudent();
        if (student == null) return;
        
        String message = InputHandler.getStringInput("Enter notification message: ");
        NotificationService.notify(student, message);
        waitForUser();
    }
    
    // Sends a notification message to all students enrolled in a selected course.
    protected void sendNotificationToCourseStudentsOnThePlatform() {
        Course course = selectCourse();
        if (course == null) return;
        
        String message = InputHandler.getStringInput("Enter announcement message: ");
        NotificationService.notifyCourseStudents(course, message);
        waitForUser();
    } 
    
    // Sends a notification message to all users.
    protected void sendNotificationToAllUsersOnThePlatform() {
        String message = InputHandler.getStringInput("Enter announcement message: ");
        NotificationService.notifyAllUsers(message);
        waitForUser();
    } 
    
    // Sends an Email message to a selected student.
    protected void sendEmailToUser() {
        Person user = selectUser();
        if (user == null) return;
        
        String subject = InputHandler.getStringInput("Enter the message subject: ");
        String message = InputHandler.getStringInput("Enter the message: ");
        NotificationService.sendEmail(user, subject, message);
        waitForUser();
    }
    
    // Sends an Email message to a selected students course.
    protected void sendEmailToCourseStudents() {
        Course course = selectCourse();
        if (course == null) return;
        
        String subject = InputHandler.getStringInput("Enter the message subject: ");
        String message = InputHandler.getStringInput("Enter the message: ");
        NotificationService.sendEmailToCourseStudents(course, subject, message);
        waitForUser();
    }
    
    // Sends an Email message to all users .
    protected void sendEmailToAllUsers() {
        String subject = InputHandler.getStringInput("Enter  the message subject : ");
        String message = InputHandler.getStringInput("Enter the message: ");
        NotificationService.sendEmailToAllUsers( subject,  message);
        waitForUser();
    }

    // Displays platform statistics
    private void showPlatformStatistics() {
        while (true) {
            System.out.println(BORDER);
            System.out.println("  PLATFORM STATISTICS");
            System.out.println(BORDER);
            System.out.println("1. View All Students");
            System.out.println("2. View All Instructors");
            System.out.println("3. Return to Main Menu");
            System.out.println(BORDER);

            int choice = InputHandler.getIntInputAsInt("Enter your choice: ");

            switch (choice) {
                case 1 -> displayStudentStatistics();
                case 2 -> displayInstructorStatistics();
                case 3 -> {
                    return;
                }
                default -> {
                    System.out.println(BORDER);
                    System.out.println("Error: Invalid selection. Please try again.");
                    System.out.println(BORDER);
                }
            }
        }
    }

    // Displays statistics for all students
    private void displayStudentStatistics() {
        System.out.println(BORDER);
        System.out.println("  STUDENT STATISTICS");
        System.out.println(BORDER);
        
        if (studentsMap.isEmpty()) {
            System.out.println("No students are currently registered in the system.");
            System.out.println(BORDER);
            waitForUser();
            return;
        }

        System.out.printf("Total Number of Students: %d%n", studentsMap.size());
        System.out.println(BORDER);
        
        // Print header
        System.out.printf("%-10s | %-20s | %-25s | %-8s | %-6s | %-15s%n",
            "ID", "Name", "Email", "Level", "GPA", "Courses");
        System.out.println(BORDER);

        // Print student data in rows
        for (Student student : studentsMap.values()) {
            System.out.printf("%-10s | %-20s | %-25s | %-8d | %-6.2f | %-15d%n",
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getLevel(),
                student.getGPA(),
                student.getEnrolledCourses().size());
        }
        System.out.println(BORDER);
        waitForUser();
    }

    // Displays statistics for all instructors
    private void displayInstructorStatistics() {
        System.out.println(BORDER);
        System.out.println("  INSTRUCTOR STATISTICS");
        System.out.println(BORDER);
        
        if (instructorsMap.isEmpty()) {
            System.out.println("No instructors are currently registered in the system.");
            System.out.println(BORDER);
            waitForUser();
            return;
        }

        System.out.printf("Total Number of Instructors: %d%n", instructorsMap.size());
        System.out.println(BORDER);
        
        // Print header
        System.out.printf("%-10s | %-20s | %-25s | %-15s%n",
            "ID", "Name", "Email", "Courses");
        System.out.println(BORDER);

        // Print instructor data in rows
        for (Instructor instructor : instructorsMap.values()) {
            System.out.printf("%-10s | %-20s | %-25s | %-15d%n",
                instructor.getId(),
                instructor.getName(),
                instructor.getEmail(),
                instructor.getTeachingCourses().size());
        }
        System.out.println(BORDER);
        waitForUser();
    }


    // Prompts the admin to select a user (student or instructor) and returns the selected user.
    protected Person selectUser() {
        int userType;
        do {
            System.out.println("\nSelect user type:");
            System.out.println("0. Go back to menu");
            System.out.println("1. Student");
            System.out.println("2. Instructor");
            
            userType = InputHandler.getIntInputAsInt("Enter choice: ");
            if (userType < 0 || userType > 2) {
                System.out.println("Invalid choice. Please try again.");
            }
        } while (userType < 0 || userType > 2);
        
        if (userType == 0) {
            return null;
        }
        
        switch (userType) {
            case 1:
                return selectStudent();
            case 2:
                return selectInstructor();
            default:
                return null;
        }
    }

    // Prompts the admin to select a student from the global list and returns the selected student.
    protected Student selectStudent() {
        if (studentsMap.isEmpty()) {
            System.out.println(BORDER);
            System.out.println("  No students are currently available.");
            System.out.println(BORDER);
            return null;
        }

        int choice;
        do {
            System.out.println(BORDER);
            System.out.println("  SELECT A STUDENT");
            System.out.println(BORDER);
            System.out.println("0. Go back to menu");
            int index = 1;
            for (Student student : studentsMap.values()) {
                System.out.println(index++ + ". " + student.getName());
            }
            choice = InputHandler.getIntInputAsInt("Enter choice: ");
            if (choice < 0 || choice > studentsMap.size()) {
                System.out.println("Invalid choice. Please try again.");
            }
        } while (choice < 0 || choice > studentsMap.size());

        if (choice == 0) {
            return null;
        }
        return new ArrayList<>(studentsMap.values()).get(choice - 1);
    }

    
    // Prompts the admin to select a student from a course  and returns the selected student.
    protected Student selectStudent(Course course) {
        if (course.getStudents().isEmpty()) {
            System.out.println(BORDER);
            System.out.println("  No students are currently enrolled in this course.");
            System.out.println(BORDER);
            return null;
        }
        
        int choice;
        do {
            System.out.println(BORDER);
            System.out.println("  SELECT A STUDENT FROM " + course.getCourseCode());
            System.out.println(BORDER);
            System.out.println("0. Go back to menu");
            int index = 1;
            for (Student student : course.getStudents()) {
                System.out.println(index++ + ". " + student.getName());
            }
            choice = InputHandler.getIntInputAsInt("Enter choice: ");
            if (choice < 0 || choice > course.getStudents().size()) {
                System.out.println("Invalid choice. Please try again.");
            }
        } while (choice < 0 || choice > course.getStudents().size());

        if (choice == 0) {
            return null;
        }
        return course.getStudents().get(choice - 1);
    }

    // Prompts the admin to select an instructor from the list and returns the selected instructor.
   private Instructor selectInstructor() {
        if (instructorsMap.isEmpty()) {
            System.out.println(BORDER);
            System.out.println("  No instructors are currently available.");
            System.out.println(BORDER);
            return null;
        }

        int choice;
        do {
            System.out.println(BORDER);
            System.out.println("  SELECT AN INSTRUCTOR");
            System.out.println(BORDER);
            System.out.println("0. Go back to menu");
            int index = 1;
            for (Instructor instructor : instructorsMap.values()) {
                System.out.println(index++ + ". " + instructor.getName());
            }
            choice = InputHandler.getIntInputAsInt("Enter choice: ");
            if (choice < 0 || choice > instructorsMap.size()) {
                System.out.println("Invalid choice. Please try again.");
            }
        } while (choice < 0 || choice > instructorsMap.size());

        if (choice == 0) {
            return null;
        }
        return new ArrayList<>(instructorsMap.values()).get(choice - 1);
    }


    // Prompts the admin to select a course from the list and returns the selected course.
    private Course selectCourse() {
        if (courses.isEmpty()) {
            System.out.println(BORDER);
            System.out.println("  No courses are currently available.");
            System.out.println(BORDER);
            return null;
        }
        
        int choice;
        do {
            System.out.println(BORDER);
            System.out.println("  SELECT A COURSE (" + courses.size() + " available)");
            System.out.println(BORDER);
            System.out.println("0. Go back to menu");
            int index = 1;
            for (Course course : courses) {
                System.out.println(index++ + ". " + course.getCourseCode());
            }
            choice = InputHandler.getIntInputAsInt("Enter choice: ");
            if (choice < 0 || choice > courses.size()) {
                System.out.println("Invalid choice. Please try again.");
            }
        } while (choice < 0 || choice > courses.size());

        if (choice == 0) {
            return null;
        }
        return courses.get(choice - 1);
    }

    // Prompts the admin to select a room from the list and returns the selected room.
    private Room selectRoom() {
        if (rooms.isEmpty()) {
            System.out.println(BORDER);
            System.out.println("  No rooms are currently available.");
            System.out.println(BORDER);
            return null;
        }
        
        int choice;
        do {
            System.out.println(BORDER);
            System.out.println("  SELECT A ROOM");
            System.out.println(BORDER);
            System.out.println("0. Go back to menu");
            int index = 1;
            for (Room room : rooms) {
                System.out.println(index++ + ". Room " + room.getRoomNumber());
            }
            choice = InputHandler.getIntInputAsInt("Enter choice: ");
            if (choice < 0 || choice > rooms.size()) {
                System.out.println("Invalid choice. Please try again.");
            }
        } while (choice < 0 || choice > rooms.size());

        if (choice == 0) {
            return null;
        }
        return rooms.get(choice - 1);
    }
    
    
    // Prompts the admin to select an time slot from a selected room booked time slots and returns the selected time slot to unreserve the room.
    private String selectTimeSlot(Room room) {
        if (room.getBookedSlots().isEmpty()) {
            System.out.println("No booked time slots are available for this room.");
            return null;
        }
        
        int choice;
        do {
            System.out.println("Select a time to unreserve:");
            System.out.println("0. Go back to menu");
            int index = 1;
            for (String slot : room.getBookedSlots()) {
                System.out.println(index++ + ". " + slot);
            }
            choice = InputHandler.getIntInputAsInt("Enter choice: ");
            if (choice < 0 || choice > room.getBookedSlots().size()) {
                System.out.println("Invalid choice. Please try again.");
            }
        } while (choice < 0 || choice > room.getBookedSlots().size());

        if (choice == 0) {
            return null;
        }
        return room.getBookedSlots().get(choice - 1);
    }
    
    //Ask user to Press Enter to continue
    protected void waitForUser() {
        System.out.println("\nPress Enter to continue...");
        Scanner in = new Scanner(System.in);
        in.nextLine();
        in.close();
    }

    // Returns the map of all students.
    public static Map<String, Student> getStudentsMap() {
        return studentsMap;
    }

    public static void setStudentsMap(Map<String, Student> newStudentsMap) {
        studentsMap = newStudentsMap;
    }

    // Returns the map of all instructors.
    public static Map<String, Instructor> getInstructorsMap() {
        return instructorsMap;
    }

    public static void setInstructorsMap(Map<String, Instructor> newInstructorsMap) {
        instructorsMap = newInstructorsMap;
    }

    // Returns the list of all courses.
    public static ArrayList<Course> getCoursesList() { // Changed method name for clarity
        return courses;
    }

    public static void setCoursesList(List<Course> newCourses) { // Changed parameter type and method name
        if (newCourses instanceof ArrayList) {
            courses = (ArrayList<Course>) newCourses;
        } else {
            courses = new ArrayList<>(newCourses);
        }
    }

    public static Map<String, User> getUsersMaps() {
        return usersMap;
    }

    public static void setUsersMaps(Map<String, User> newUsersMaps) {
        usersMap = newUsersMaps;
    }

    public static ArrayList<Room> getRooms() {
        return rooms;
    }

    public static void setRooms(List<Room> newRooms) {
        if (newRooms instanceof ArrayList) {
            rooms = (ArrayList<Room>) newRooms;
        } else {
            rooms = new ArrayList<>(newRooms);
        }
    }

    // Returns the map of all admins.
    public static Map<String, String> getAdminsMap() {
        return AdminsMap;
    }
    
    
}
