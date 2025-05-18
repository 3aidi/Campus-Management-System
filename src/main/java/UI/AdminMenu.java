package UI;

import utils.InputHandler;
import entities.Assignment;
import entities.Course;
import entities.campus.Room;
import entities.people.*;
import services.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.List; // Added for List type

public class AdminMenu {
    private static Map<String, Student> studentsMap = new HashMap<>(); // Keep it non-final to allow reassignment
    private static Map<String, Instructor> instructorsMap = new HashMap<>(); // Keep it non-final to allow reassignment
    private static ArrayList<Course> courses = new ArrayList<>(); // Keep it non-final to allow reassignment

    private static final Map<String, String> AdminsMap = new HashMap<>();
    static {
        AdminsMap.put("mahmoud@ksiu.com", "mahmoud");
        AdminsMap.put("khaled@ksiu.com", "khaled");
        AdminsMap.put("rawan@ksiu.com", "rawan");
        AdminsMap.put("sandy@ksiu.com", "sandy");
    }
    private static Map<String, User> UsersMaps = new HashMap<>(); // Made non-final
    
    
    private static ArrayList<Room> rooms = new ArrayList<>(); // Made non-final

    public void start() {
        while (true) {
            String border = "=".repeat(30);
            System.out.println(border);
            System.out.println("  ADMIN MENU");
            System.out.println(border);
            System.out.println("User Management:");
            System.out.println("1. Create Student Account");
            System.out.println("2. Create Instructor Account");
            System.out.println("3. Create New Course");
            System.out.println("4. Add New Room");
            System.out.println("5. Enroll Student in Course");
            System.out.println("6. Drop Student from Course");
            System.out.println("7. Assign Instructor to Course");
            System.out.println("8. Remove Instructor from Course");

            System.out.println("\nRoom Management:");
            System.out.println("9. Reserve Room");
            System.out.println("10. Cancel Room Reservation");
            System.out.println("11. View Room Schedule");

            System.out.println("\nNotifications:");
            System.out.println("12. Send Notification to Student  on the platform");
            System.out.println("13. Send Notifications to All Students in Course on the platform");
            System.out.println("14. Send Notifications to All Users on the platform");
            System.out.println("15. Send Email to User");
            System.out.println("16. Send Emails to All Students in Course ");
            System.out.println("17. Send Emails to All Users ");

            System.out.println("\n18. Logout");

            int choice = InputHandler.getIntInput("Enter your choice: ");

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
                case 18 -> {
                    System.out.println("Logging out...");
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

   // Creates a new student account by gathering input and adding the student to the system.
    private void createStudentAccount() {
        System.out.println("\nCreate Student Account");
        String id = InputHandler.getUniqueIdInput("Enter student ID: ", UsersMaps);
        String name = InputHandler.getNameInput("Enter student name: ");
        int level = InputHandler.getStudentLevel("Enter student level (1-7): ");
        String email = InputHandler.getUniqueEmailInput("Enter student email: ", UsersMaps);
        String password = InputHandler.getStringInput("Enter password : ");
        
        Student student = new Student(id, name, email, password, level);


        studentsMap.put(email, student);

        UsersMaps.put(email, student);
        
        System.out.println("Student account created successfully!");
        waitForUser();
    }

    // Creates a new instructor account by gathering input and adding the instructor to the system.
    private void createInstructorAccount() {
        System.out.println("\nCreate Instructor Account");
        String id = InputHandler.getUniqueIdInput("Enter instructor ID: ", UsersMaps);
        String name = InputHandler.getNameInput("Enter instructor name: ");
        String email = InputHandler.getUniqueEmailInput("Enter instructor email: ", UsersMaps);
        String password = InputHandler.getStringInput("Enter password : ");
  
        Instructor instructor = new Instructor(id, name, email, password);
        instructorsMap.put(email, instructor);
        UsersMaps.put(email, instructor);
        System.out.println("Instructor account created successfully!");
        waitForUser();
    }
    
    // Creates a new course by gathering course details and adding it to the system.
    private void addCourse() {
        System.out.println("\nCreate Course");
        String name = InputHandler.getStringInput("Enter course name: ");
        String code = InputHandler.getStringInput("Enter course code: ");
        
        Course course = new Course(code, name);
        courses.add(course);
        System.out.println("Course added: " + name);
        waitForUser();
    }

    // Creates a new room by gathering room details and adding it to the system.
    private void addRoom() {
        System.out.println("\nCreate Room");
        String building = InputHandler.getNameInput("Enter building name: ");
        String roomNumber = InputHandler.getIdInput("Enter room number: ");
        int capacity = InputHandler.getCapacity("Enter room capacity: ");
        
        Room room = new Room(capacity, roomNumber, building);
        rooms.add(room);
        System.out.println("Room added: " + roomNumber + " in " + building);
        waitForUser();
    }

    // Enrolls a selected student in a selected course using the CourseService.
    protected void enrollStudent() {
        Course course = selectCourse();
        if (course == null) return;
        
        Student student = selectStudent();      
        if (student == null) return;
        
        CourseService.enrolStudent(course, student);
        System.out.println( student.getName() + " is Enrolled  in " + course.getCourseName());
        waitForUser();
    }

    // Drops a selected student from a selected course using the CourseService.
    protected void dropStudent() {     
        Course course = selectCourse();
        if (course == null) return;
        
        Student student = selectStudent(course);   
        if (student == null) return;
        
        CourseService.dropStudent(course, student);
        System.out.println("Dropped " + student.getName() + " from " + course.getCourseCode());
        waitForUser();
    }

    // Assigns a selected instructor to a selected course using the CourseService.
    private void assignInstructor() {
        Course course = selectCourse();
        if (course == null) return;
        
        Instructor instructor = selectInstructor();   
        if (instructor == null) return;
        
        CourseService.assignInstructor(course, instructor);
        System.out.println("Assigned " + instructor.getName() + " to " + course.getCourseCode());
        waitForUser();
    }

    // Removes a selected instructor from a selected course using the CourseService.
    private void dropInstructor() {
        Course course = selectCourse();
        if (course == null) return;
        
        if (course.getInstructor() == null) {
            System.out.println("No instructor assigned to this course.");
            waitForUser();
            return;
        }
        
        CourseService.removeInstructor(course);
        System.out.println("Dropped " + course.getInstructor().getName() + " from " + course.getCourseCode());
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

    // Prompts the admin to select a student from the global list and returns the selected student.
    protected Student selectStudent() {
        if (studentsMap.isEmpty()) {
            System.out.println("No students available.");
            return null;
        }

        System.out.println("Select a student:");
        ArrayList<Student> studentList = new ArrayList<>(studentsMap.values());

        for (int i = 0; i < studentList.size(); i++) {
            System.out.println((i + 1) + ". " + studentList.get(i).getName());
        }

        int choice = -1;
        while (choice < 1 || choice > studentList.size()) {
            choice = InputHandler.getIntInput("Enter choice: ");
            if (choice < 1 || choice > studentList.size()) {
                System.out.println("Invalid choice. Please try again.");
            }
        }

        return studentList.get(choice - 1);
    }

    
    // Prompts the admin to select a student from a course  and returns the selected student.
    protected Student selectStudent(Course course) {
           if (course.getStudents().isEmpty()) {
               System.out.println("No students available.");
               return null;
           }
           System.out.println("Select a student:");
           for (int i = 0; i < course.getStudents().size(); i++) {
               System.out.println((i + 1) + ". " + course.getStudents().get(i).getName());
           }
           
           int choice = -1;
           while (choice < 1 || choice > course.getStudents().size()){
               choice = InputHandler.getIntInput("Enter choice: ");
               if (choice < 1 || choice > course.getStudents().size()){
                    System.out.println("Invalid choice. Please try again.");
               }
           }
           return course.getStudents().get(choice - 1);
       }

    // Prompts the admin to select an instructor from the list and returns the selected instructor.
   private Instructor selectInstructor() {
        if (instructorsMap.isEmpty()) {
            System.out.println("No instructors available.");
            return null;
        }

        System.out.println("Select an instructor:");
        ArrayList<Instructor> instructorList = new ArrayList<>(instructorsMap.values());

        for (int i = 0; i < instructorList.size(); i++) {
            System.out.println((i + 1) + ". " + instructorList.get(i).getName());
        }

        int choice = -1;
        while (choice < 1 || choice > instructorList.size()) {
            choice = InputHandler.getIntInput("Enter choice: ");
            if (choice < 1 || choice > instructorList.size()) {
                System.out.println("Invalid choice. Please try again.");
            }
        }

        return instructorList.get(choice - 1);
    }


    // Prompts the admin to select a course from the list and returns the selected course.
    private Course selectCourse() {
        if (courses.isEmpty()) {
            System.out.println("No courses available.");
            return null;
        }
        int choice = -1;
        while (choice < 1 || choice > courses.size()) {
            System.out.println("Select a course (" + courses.size() + " available):");
            for (int i = 0; i < courses.size(); i++) {
                System.out.println((i + 1) + ". " + courses.get(i).getCourseCode());
            }
            choice = InputHandler.getIntInput("Enter choice: ");
            if (choice < 1 || choice > courses.size()) {
                System.out.println("Invalid choice. Please try again.");
            }
        }
        return courses.get(choice - 1);
    }

    // Prompts the admin to select a room from the list and returns the selected room.
    private Room selectRoom() {
        if (rooms.isEmpty()) {
            System.out.println("No rooms available.");
            return null;
        }
        int choice = -1;
        while (choice < 1 || choice > rooms.size()) {
            System.out.println("Select a room (" + rooms.size() + " available):");
            for (int i = 0; i < rooms.size(); i++) {
                System.out.println((i + 1) + ". Room " + rooms.get(i).getRoomNumber());
            }
            choice = InputHandler.getIntInput("Enter choice: ");
            if (choice < 1 || choice > rooms.size()) {
                System.out.println("Invalid choice. Please try again.");
            }
        }
        return rooms.get(choice - 1);
    }

    // Prompts the admin to select an assignment from a selected course and returns the selected assignment.
    protected Assignment selectAssignment(Course course) {
        if (course.getAssignments().isEmpty()) {
            System.out.println("No assignments available for this course.");
            return null;
        }
        int choice = -1;
        while (choice < 1 || choice > course.getAssignments().size()) {
            System.out.println("Select an assignment:");
            for (int i = 0; i < course.getAssignments().size(); i++) {
                System.out.println((i + 1) + ". " + course.getAssignments().get(i).getTitle());
            }
            choice = InputHandler.getIntInput("Enter choice: ");
            if (choice < 1 || choice > course.getAssignments().size()) {
                System.out.println("Invalid choice. Please try again.");
            }
        }
        return course.getAssignments().get(choice - 1);
    }
    
    
    // Prompts the admin to select an time slot from a selected room booked time slots and returns the selected time slot.
    private String selectTimeSlot(Room room) {
        if (room.getBookedSlots().isEmpty()) {
            System.out.println("No booked slots available for this room.");
            return null;
        }
        int choice = -1;
        while (choice < 1 || choice > room.getBookedSlots().size()) {
            System.out.println("Select a time to unreserve :");
            for (int i = 0; i < room.getBookedSlots().size(); i++) {
                System.out.println((i + 1) + ". " + room.getBookedSlots().get(i));
            }
            choice = InputHandler.getIntInput("Enter choice: ");
            if (choice < 1 || choice > room.getBookedSlots().size()) {
                System.out.println("Invalid choice. Please try again.");
            }
        }
        return room.getBookedSlots().get(choice - 1);
    }
    
    //Ask user to Press Enter to continue
    protected void waitForUser() {
        System.out.print("Press Enter to continue...");
        Scanner in = new Scanner (System.in);
        String key = in.nextLine();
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
        return UsersMaps;
    }

    public static void setUsersMaps(Map<String, User> newUsersMaps) {
        UsersMaps = newUsersMaps;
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
    
    // Prompts the admin to select a user (student or instructor) and returns the selected user.
    protected Person selectUser() {
        System.out.println("\nSelect user type:");
        System.out.println("1. Student");
        System.out.println("2. Instructor");
        
        int userType = InputHandler.getIntInput("Enter choice: ");
        
        switch (userType) {
            case 1:
                return selectStudent();
            case 2:
                return selectInstructor();
            default:
                System.out.println("Invalid choice. Please try again.");
                return selectUser();
        }
    }
}
