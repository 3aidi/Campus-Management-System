package UI;

import utils.InputHandler;
import entities.Assignment;
import entities.Course;
import entities.people.Student;
import entities.people.Instructor;
import entities.campus.Room;
import services.NotificationService;
import services.Scheduler;
import services.CourseService;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class AdminMenu {
    private static final Map<String, Student> studentsMap = new HashMap<>();
    private static final Map<String, Instructor> instructorsMap = new HashMap<>();
    private static final Map<String, String> AdminsMap = new HashMap<>();

    static {
        AdminsMap.put("admin1@ksiu.com", "admin123");
        AdminsMap.put("admin2@ksiu.com", "123456");
        AdminsMap.put("admin3@ksiu.com", "654321");
    }

    private static final ArrayList<Course> courses = new ArrayList<>();
    private static final ArrayList<Room> rooms = new ArrayList<>();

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
            System.out.println("12. Send Notification to Student");
            System.out.println("13. Send Notification to All Students in Course");

            System.out.println("\nCourse Information:");
            System.out.println("14. View Available Courses");
            System.out.println("15. View Course Details");

            System.out.println("\n16. Logout");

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
                case 12 -> sendNotificationToStudent();
                case 13 -> sendNotificationToCourseStudents();
                case 14 -> viewAvailableCourses();
                case 15 -> getCourseDetails();
                case 16 -> {
                    System.out.println("Logging out...");
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void createStudentAccount() {
        System.out.println("\nCreate Student Account");
        String email = InputHandler.getUniqueEmailInput("Enter student email: ", studentsMap);
        String password = InputHandler.getStringInput("Enter password : ");
        String id = InputHandler.getUniqueIdInput("Enter student ID: ", studentsMap);
        String name = InputHandler.getNameInput("Enter student name: ");
        int level = InputHandler.getStudentLevel("Enter student level (1-7): ");

        Student student = new Student(id, name, email, password, level);
        studentsMap.put(email, student);
        System.out.println("Student account created successfully!");
    }

    private void createInstructorAccount() {
        System.out.println("\nCreate Instructor Account");
        String email = InputHandler.getUniqueEmailInput("Enter instructor email: ", instructorsMap);
        String password = InputHandler.getStringInput("Enter password : ");
        String id = InputHandler.getUniqueIdInput("Enter instructor ID: ", instructorsMap);
        String name = InputHandler.getNameInput("Enter instructor name: ");

        Instructor instructor = new Instructor(id, name, email, password);
        instructorsMap.put(email, instructor);
        System.out.println("Instructor account created successfully!");
    }

    protected void addCourse() {
        String code = InputHandler.getStringInput("Enter course code: ");
        String name = InputHandler.getStringInput("Enter course name: ");
        Course course = new Course(code, name);
        courses.add(course);
        System.out.println("Course added: " + code);
    }

    protected void addRoom() {
        String roomNumber = InputHandler.getIdInput("Enter room number: ");
        int capacity = InputHandler.getCapacity("Enter room capacity: ");
        String building = InputHandler.getNameInput("Enter building: ");
        Room room = new Room(capacity, roomNumber, building);
        rooms.add(room);
        System.out.println("Room added: " + roomNumber);
    }

    protected void enrollStudent() {
        Student student = selectStudent();
        Course course = selectCourse();
        CourseService.enrolStudent(course, student);
        System.out.println("Enrolled " + student.getName() + " in " + course.getCourseCode());
    }

    protected void dropStudent() {
        Student student = selectStudent();
        Course course = selectCourse();
        CourseService.dropStudent(course, student);
        System.out.println("Dropped " + student.getName() + " from " + course.getCourseCode());
    }

    protected void assignInstructor() {
        Instructor instructor = selectInstructor();
        Course course = selectCourse();
        CourseService.assignInstructor(course, instructor);
        System.out.println("Assigned " + instructor.getName() + " to " + course.getCourseCode());
    }

    protected void dropInstructor() {
        Instructor instructor = selectInstructor();
        Course course = selectCourse(instructor);
        CourseService.removeInstructor(course, instructor);
        System.out.println("Dropped " + instructor.getName() + " from " + course.getCourseCode());
    }

    protected void scheduleRoom() {
        Room room = selectRoom();
        String timeSlot = InputHandler.getTimeSlot("Enter time slot (e.g., Mon 9-10): ");
        Scheduler.scheduleRoom(room, timeSlot);
    }

    protected void unreserveRoom() {
        Room room = selectRoom();
        String timeSlot = InputHandler.getTimeSlot("Enter time slot to unreserve (e.g., Mon 9-10): ");
        Scheduler.unreserveRoom(room, timeSlot);
    }

    protected void viewRoomSchedule() {
        Room room = selectRoom();
        Scheduler.viewSchedule(room);
    }

    protected void sendNotificationToStudent() {
        Student student = selectStudent();
        String message = InputHandler.getStringInput("Enter notification message: ");
        NotificationService.notify(student, message);
    }

    protected void sendNotificationToCourseStudents() {
        Course course = selectCourse();
        String message = InputHandler.getStringInput("Enter announcement message: ");
        NotificationService.notifyCourseStudents(course, message);
    }

    protected void viewAvailableCourses() {
        CourseService.viewAvailableCourses(courses);
    }

    protected void getCourseDetails() {
        Course c = selectCourse();
        System.out.println(c.toString());
    }

    protected Student selectStudent() {
        if (studentsMap.isEmpty()) {
            System.out.println("No students available.");
            return null;
        }
        System.out.println("Select a student:");
        int index = 1;
        for (Student s : studentsMap.values()) {
            System.out.println(index + ". " + s.getName());
            index++;
        }
        int choice = -1;
        while (choice < 1 || choice > studentsMap.size()) {
            choice = InputHandler.getIntInput("Enter choice: ");
            if (choice < 1 || choice > studentsMap.size()) {
                System.out.println("Invalid choice. Please try again.");
            }
        }
        return (Student) studentsMap.values().toArray()[choice - 1];
    }

    protected Instructor selectInstructor() {
        if (instructorsMap.isEmpty()) {
            System.out.println("No instructors available.");
            return null;
        }
        System.out.println("Select an instructor:");
        int index = 1;
        for (Instructor i : instructorsMap.values()) {
            System.out.println(index + ". " + i.getName());
            index++;
        }
        int choice = -1;
        while (choice < 1 || choice > instructorsMap.size()) {
            choice = InputHandler.getIntInput("Enter choice: ");
            if (choice < 1 || choice > instructorsMap.size()) {
                System.out.println("Invalid choice. Please try again.");
            }
        }
        return (Instructor) instructorsMap.values().toArray()[choice - 1];
    }

    protected Course selectCourse() {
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

    protected Course selectCourse(Instructor inst) {
        if (inst.getTeachingCourses().isEmpty()) {
            System.out.println("No courses available for this instructor.");
            return null;
        }
        int choice = -1;
        while (choice < 1 || choice > inst.getTeachingCourses().size()) {
            System.out.println("Select one of your courses:");
            for (int i = 0; i < inst.getTeachingCourses().size(); i++) {
                System.out.println((i + 1) + ". " + inst.getTeachingCourses().get(i).getCourseCode());
            }
            choice = InputHandler.getIntInput("Enter choice: ");
            if (choice < 1 || choice > inst.getTeachingCourses().size()) {
                System.out.println("Invalid choice. Please try again.");
            }
        }
        return inst.getTeachingCourses().get(choice - 1);
    }

    protected Room selectRoom() {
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

    protected Assignment selectAssignment(Course course) {
        if (course == null || course.getAssignments().isEmpty()) {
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

    public static Map<String, Student> getStudentsMap() {
        return studentsMap;
    }

    public static Map<String, Instructor> getInstructorsMap() {
        return instructorsMap;
    }

    public static Map<String, String> getAdminsMap() {
        return AdminsMap;
    }
}
