package UI;

import entities.Course;
import entities.people.Instructor;
import entities.people.Student;
import java.time.LocalDate;
import services.CourseService;
import services.NotificationService;
import utils.InputHandler;

public class InstructorMenu extends AdminMenu {
    private Instructor inst;

    // Method to start the instructor menu and handle user choices
    public void start( Instructor instructor) {
        inst = instructor;
        if (inst == null) {
            System.out.println("Cannot proceed without selecting an Instructor.");
            return;
        }
        while (true) {
            String border = "=".repeat(20);
            System.out.println(border);
            System.out.println("  HI " + inst.getName());
            System.out.println(border);
            
            // Display menu options
             System.out.println("1. Enroll Student in Your Course");
             System.out.println("2. Drop Student from Your Course");
             System.out.println("3. View Your Course Details");
             System.out.println("4. Assign Grade to Student");
             System.out.println("5. Send Notification to Student");
             System.out.println("6. Send Notification to All Students in Course");
             System.out.println("7. Reserve Room");
             System.out.println("8. Cancel Room Reservation");
             System.out.println("9. Create New Assignment");
             System.out.println("10. View All Assignment Submissions");
             System.out.println("11. View Your Messages (" + inst.getMessages().size() + " messages)");
             System.out.println("12. View Profile");
             System.out.println("13. Log Out");
             int choice = InputHandler.getIntInput("Enter your choice: ");


            switch (choice) {
                case 1 -> enrollStudent();                // Enroll a student in the course
                case 2 -> dropStudent();                  // Drop a student from the course
                case 3 -> getCoursesDetails();           // Get course details
                case 4 -> gradeStudent();                 // Grade a student
                case 5 -> sendNotificationToStudent();   // Send notification to a student
                case 6 -> sendNotificationToCourseStudents(); // Send notification to all course students
                case 7 -> scheduleRoom();                // Reserve a room for the course
                case 8 -> unreserveRoom();               // Unreserve a room
                case 9 -> createAssignment();            // Create a new assignment
                case 10 -> viewStudentsAssignments();    // View all assignment submissions from students
                case 11 -> inst.readMessages();// View the instructor's messages
                case 12 -> inst.viewProfile();           // View the instructor's profile
                case 13 -> {
                    System.out.println("Logging out...");
                    return; // Log out of the instructor menu
                }
                default -> System.out.println("Invalid choice."); // Handle invalid input
            }
        }
    }

    // Method to enroll a student in a course
    @Override
    protected void enrollStudent() {
        Course course = selectCourse(inst);
        Student student = selectStudent(course);      
        CourseService.enrolStudent(course, student);   // Enroll student in the selected course
        System.out.println("Enrolled " + student.getName() + " in " + course.getCourseCode());
    }

    // Method to drop a student from a course
    @Override
    protected void dropStudent() {
        Course course = selectCourse(inst);
        Student student = selectStudent(course);
        CourseService.dropStudent(course, student); // Drop the student from the selected course
        System.out.println("Dropped " + student.getName() + " from " + course.getCourseCode());  
    }

    // Method to send a notification to a specific student
    @Override
    protected void sendNotificationToStudent() {
        Course course = selectCourse(inst);
        Student student = selectStudent(course);
        String message = InputHandler.getStringInput("Enter notification message: ");
        NotificationService.notify(student, message); // Send the notification to the selected student
      
    }

    // Method to create an assignment for a course
    protected void createAssignment() {
        Course c = selectCourse(inst);
        String title = InputHandler.getNameInput("Set the Assignment title: ");
        String desc = InputHandler.getStringInput("Set the Assignment description: ");
        LocalDate deadline = InputHandler.getDateInput("Set the Assignment deadline: ");
        CourseService.createAssignmentForCourse(c, title, desc, deadline);  // Create the assignment for the selected course
    }

    // Method to grade a student in a course
    protected void gradeStudent() {
        Course course = selectCourse(inst);
        Student student = selectStudent(course);
        if (student != null && course != null) {
            String gpa = InputHandler.getGpaInput("Set the GPA: ");
            double gg = Double.parseDouble(gpa);
            student.setGPA(gg); // Set the GPA for the student in the selected course
            System.out.println(student.getName() + " GPA is set to : " + student.getGPA());
        }
    }

    // Method to get the details of a selected course
    protected void getCoursesDetails() {
        Course course = selectCourse(inst);
        System.out.println(course.toString()); // Display the instrutor course details
    }

    // Method to select a student from a specific course
    protected Student selectStudent(Course c) {
        if (c.getStudents().isEmpty()) {
            System.out.println("No students available.");
            return null;
        }
        System.out.println("Select a student:");
        for (int i = 0; i < c.getStudents().size(); i++) {
            System.out.println((i + 1) + ". " + c.getStudents().get(i).getName());
        }
        int choice = InputHandler.getIntInput("Enter choice: ");
        return (choice > 0 && choice <= c.getStudents().size()) ? c.getStudents().get(choice - 1) : null;
    }

    // Method to view all assignments submitted by students in a course
    protected void viewStudentsAssignments() {
        Course c = selectCourse();
        CourseService.viewAllAssignmentsSubmittedByStudents(c); // View all submissions for the course
    }
}
