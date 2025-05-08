package UI;

import utils.InputHandler;
import entities.Assignment;
import entities.Course;
import entities.people.Student;
import entities.people.Instructor;
import entities.campus.Room;
import services.NotificationService;
import services.Scheduler;
import java.util.ArrayList;
import services.CourseService;

public class AdminMenu {
    private static final ArrayList<Student> students = new ArrayList<>();
    private static final ArrayList<Instructor> instructors = new ArrayList<>();
    private static final ArrayList<Course> courses = new ArrayList<>();
    private static final ArrayList<Room> rooms = new ArrayList<>();

    // Main method to display the admin menu and handle user input
    public void start() {
        while (true) {
            String border = "=".repeat(30);
            System.out.println(border);
            System.out.println("  CAMPUS MANAGEMENT SYSTEM");
            System.out.println(border);
            System.out.println("1. Register New Student");  
            System.out.println("2. Register New Instructor");
            System.out.println("3. Create New Course");
            System.out.println("4. Add New Room");
            System.out.println("5. Enroll Student in Course");
            System.out.println("6. Drop Student from Course");
            System.out.println("7. Assign Instructor to Course");
            System.out.println("8. Remove Instructor from Course");
            System.out.println("9. Reserve Room");
            System.out.println("10. Cancel Room Reservation");
            System.out.println("11. View Room Schedule");
            System.out.println("12. Send Notification to Student");  
            System.out.println("13. Send Notification to All Students in Course");  
            System.out.println("14. View Available Courses");
            System.out.println("15. View Course Details");
            System.out.println("16. Log Out");
            int choice = InputHandler.getIntInput("Enter your choice: ");


            switch (choice) {
                case 1 -> addStudent();
                case 2 -> addInstructor();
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
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    // Method to add a new student
    protected void addStudent() {
        String id = InputHandler.getStudentIdInput("Enter student ID: " , students);
        String name = InputHandler.getNameInput("Enter student name: ");
        String email = InputHandler.getEmailInput("Enter student email: ");
        int level = InputHandler.getStudentLevel("Enter student level (1-7): ");
        Student s = new Student(id, name, email, level);
        students.add(s);
        System.out.println("Student added: " + name);
    }

    // Method to add a new instructor
    protected void addInstructor() {
        String id = InputHandler.getInstructorIdInput("Enter instructor ID: " , instructors);
        String name = InputHandler.getNameInput("Enter instructor name: ");
        String email = InputHandler.getEmailInput("Enter instructor email: ");
        Instructor instructor = new Instructor(id, name, email);
        instructors.add(instructor);
        System.out.println("Instructor added: " + name);
    }

    // Method to add a new course
    protected void addCourse() {
        String code = InputHandler.getStringInput("Enter course code: ");
        String name = InputHandler.getStringInput("Enter course name: ");
        Course course = new Course(code, name);
        courses.add(course);
        System.out.println("Course added: " + code);
    }

    // Method to add a new room
    protected void addRoom() {
        String roomNumber = InputHandler.getIdInput("Enter room number: ");
        int capacity = InputHandler.getCapacity("Enter room capacity: ");       
        String building = InputHandler.getNameInput("Enter building: ");
        Room room = new Room(capacity, roomNumber, building);
        rooms.add(room);
        System.out.println("Room added: " + roomNumber);
    }

    // Method to enroll a student in a course
    protected void enrollStudent() {
        Student student = selectStudent();
        Course course = selectCourse();
        if (student != null && course != null) {
            
            CourseService.enrolStudent(course, student);
            System.out.println("Enrolled " + student.getName() + " in " + course.getCourseCode());
        }
    }

    
    // Method to drop a student from a course
    protected void dropStudent() {
        Student student = selectStudent();
        Course course = selectCourse();
        if (student != null && course != null) {
             CourseService.dropStudent(course, student);
            System.out.println("Dropped " + student.getName() + " from " + course.getCourseCode());
        }
    }

    // Method to assign an instructor to a course
    protected void assignInstructor() {
        Instructor instructor = selectInstructor();
        Course course = selectCourse();
        if (instructor != null && course != null) {
             CourseService.assignInstructor(course, instructor);
            System.out.println("Assigned " + instructor.getName() + " to " + course.getCourseCode());
        }
    }

    // Method to drop an instructor from a course
    protected void dropInstructor() {
        Instructor instructor = selectInstructor();
        Course course = selectCourse(instructor);
        if (instructor != null && course != null) {
            CourseService.removeInstructor(course, instructor );
            System.out.println("Dropped " + instructor.getName() + " from " + course.getCourseCode());
        }
    }

    // Method to schedule a room for a specific time slot
    protected void scheduleRoom() {
        Room room = selectRoom();
        if (room != null) {
            String timeSlot = InputHandler.getTimeSlot("Enter time slot (e.g., Mon 9-10): ");
            Scheduler.scheduleRoom(room, timeSlot);
        }
    }

    // Method to unreserve a room for a specific time slot
    protected void unreserveRoom() {
        Room room = selectRoom();
        if (room != null) {
            String timeSlot = InputHandler.getTimeSlot("Enter time slot to unreserve (e.g., Mon 9-10): ");
            Scheduler.unreserveRoom(room, timeSlot);
        }
    }

    // Method to view the schedule of a room
    protected void viewRoomSchedule() {
        Room room = selectRoom();
        if (room != null) {
            Scheduler.viewSchedule(room);
        }
    }

    // Method to send a notification to a specific student
    protected void sendNotificationToStudent() {
        Student student = selectStudent();
        if (student != null) {
            String message = InputHandler.getStringInput("Enter notification message: ");
            NotificationService.notify(student, message);
        }
    }

    // Method to send a notification to all students enrolled in a specific course
    protected void sendNotificationToCourseStudents() {
        Course course = selectCourse();
        if (course != null) {
            String message = InputHandler.getStringInput("Enter announcement message: ");
            NotificationService.notifyCourseStudents(course, message);
        }
    }

    // Method to display available courses
    protected void viewAvailableCourses() {
        CourseService.viewAvailableCourses(courses);
    }

    // Method to display details of a selected course
    protected void getCourseDetails() {
        Course c = selectCourse();
        if (c != null) {
            System.out.println(c.toString());
        }
    }

    // Method to select a student from the list
   protected Student selectStudent() {
       
    if (students.isEmpty()) {
        System.out.println("No students available.");
        return null;
    }
    int choice = -1;
    while (choice < 1 || choice > students.size()) {
        System.out.println("Select a student (" + students.size() + " available):");
        for (int i = 0; i < students.size(); i++) {
            System.out.println((i + 1) + ". " + students.get(i).getName());
        }
        choice = InputHandler.getIntInput("Enter choice: ");
        if (choice < 1 || choice > students.size()) {
            System.out.println("Invalid choice. Please try again.");
        }
    }
    return students.get(choice - 1);
}


    // Method to select an instructor from the list
   protected Instructor selectInstructor() {
    if (instructors.isEmpty()) {
        System.out.println("No instructors available.");
        return null;
    }
    int choice = -1;
    while (choice < 1 || choice > instructors.size()) {
       System.out.println("Select a instructor  (" + instructors.size() + " available):");
        for (int i = 0; i < instructors.size(); i++) {
            System.out.println((i + 1) + ". " + instructors.get(i).getName());
        }
        choice = InputHandler.getIntInput("Enter choice: ");
        if (choice < 1 || choice > instructors.size()) {
            System.out.println("Invalid choice. Please try again.");
        }
    }
    return instructors.get(choice - 1);
}

    // Method to select a course from the list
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

    
        // Method to select a course from the instructor teaching courses list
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

    

    // Method to select a room from the list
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

    
    
        // Method to select a Assignment from the list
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

    
}
