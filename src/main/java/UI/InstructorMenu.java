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
    public void start(Instructor inst) {
    
        this.inst = inst; // Assign the passed instructor

        while (true) {
            String border = "=".repeat(20);
            System.out.println(border);
            System.out.printf("  WELCOME %s", inst.getName());
            System.out.println(border);

            // Display menu options
            System.out.println("1. Enroll Student in Your Course");
            System.out.println("2. Remove Student from Your Course");
            System.out.println("3. Create New Assignment");
            System.out.println("4. View Assignment Submissions");
            System.out.println("5. Assign Student GPA");
            System.out.println("6. View Your Courses Details");
            System.out.println("7. Reserve Room");
            System.out.println("8. Cancel Room Reservation");
            System.out.println("9. View Messages (" + inst.getMessages().size() + " unread)");
            System.out.println("10. Send Notification to Student on the Platform");
            System.out.println("11. Send Notification to All Students in Course on the Platform");
            System.out.println("12. Send Email to Student");
            System.out.println("13. Send Email to All Students in Course");
            System.out.println("14. View Profile Information");
            System.out.println("15. Log Out");

            int choice = InputHandler.getIntInputAsInt("Enter your choice: ");

            switch (choice) {
                case 1 -> enrollStudent();
                case 2 -> dropStudent();
                case 3 -> createAssignment();
                case 4 -> viewStudentsAssignments();
                case 5 -> gradeStudent();
                case 6 -> getCoursesDetails();
                case 7 -> scheduleRoom();
                case 8 -> unreserveRoom();
                case 9 -> inst.readMessages();
                case 10 -> sendNotificationToStudentOnThePlatform();
                case 11 -> sendNotificationToCourseStudentsOnThePlatform();
                case 12 -> sendEmailToStudent();
                case 13 -> sendEmailToCourseStudents();
                case 14 -> inst.viewProfile();
                case 15 -> {
                    System.out.println("Logging out...");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
        
    }
    
    @Override
    protected void enrollStudent() {
        Course course = selectCourse(inst);
        if( course != null ) {
            Student student = selectStudent();
            CourseService.enrolStudent(course, student);

            System.out.println("Enrolled " + student.getName() + " in " + course.getCourseCode());
            waitForUser();     
        }      
    }

    @Override
    protected void dropStudent() {
        Course course = selectCourse(inst);
        Student student = selectStudent(course);
        CourseService.dropStudent(course, student);
        
        System.out.println("Dropped " + student.getName() + " from " + course.getCourseCode());
        waitForUser();
    }

    @Override
    protected void sendNotificationToStudentOnThePlatform() {
        Course course = selectCourse(inst);
        Student student = selectStudent(course);
        String message = InputHandler.getStringInput("Enter notification message: ");
        NotificationService.notify(student, message);
        
        System.out.println("Notification sent to " + student.getName());
        waitForUser();
    }

    @Override
    protected void sendNotificationToCourseStudentsOnThePlatform() {
        Course course = selectCourse(inst);
        String message = InputHandler.getStringInput("Enter announcement message: ");
        NotificationService.notifyCourseStudents(course, message);
        System.out.println("Notification sent to all students in " + course.getCourseCode());
        waitForUser();
    }

    
    protected void sendEmailToStudent() {
        Course course = selectCourse(inst);
        Student student = selectStudent(course);
        String subject = InputHandler.getStringInput("Enter email subject: ");
        String message = InputHandler.getStringInput("Enter email message: ");
        NotificationService.sendEmail(student, subject, message);
        System.out.println("Email sent to " + student.getName());
        waitForUser();
    }
    
    // Sends an Email message to a selected students course.
    @Override
    protected void sendEmailToCourseStudents() {
        Course course = selectCourse(inst);
        String subject = InputHandler.getStringInput("Enter email subject: ");
        String message = InputHandler.getStringInput("Enter email message: ");
        NotificationService.sendEmailToCourseStudents(course, subject, message);
        System.out.println("Email sent to all students in " + course.getCourseCode());
        waitForUser();
    }
    

    private void createAssignment() {
        Course course = selectCourse(inst);
        String title = InputHandler.getNameInput("Set the Assignment title: ");
        String desc = InputHandler.getStringInput("Set the Assignment description: ");
        LocalDate deadline = InputHandler.getDateInput("Set the Assignment deadline: ");
        CourseService.createAssignmentForCourse(course, title, desc, deadline);
        
        System.out.println("Assignment created successfully.");
        waitForUser();
    }

    private void gradeStudent() {
        Course course = selectCourse(inst);
        Student student = selectStudent(course);
        String gpa = InputHandler.getGpaInput("Set the GPA: ");
        student.setGPA( Double.parseDouble(gpa) );

        System.out.println(student.getName() + " GPA is set to: " + student.getGPA());
        waitForUser();
    }

    private void getCoursesDetails() {
        for (Course course : inst.getTeachingCourses()) {
            System.out.println(course);
        }
        waitForUser();
    }

    private void viewStudentsAssignments() {
        Course course = selectCourse(inst); 
        CourseService.viewAllAssignmentsSubmittedByStudents(course);
        waitForUser();
    }
    
    // Prompts the instructor  to select a course that a specific he is teaching and returns the selected course.
    private  Course selectCourse(Instructor inst) {
        if (inst.getTeachingCourses().isEmpty()) {
            System.out.println("No courses are currently assigned to this instructor.");
            return null ;
        }
        int choice = -1;
        while (choice < 1 || choice > inst.getTeachingCourses().size()) {
            System.out.println("Select one of your assigned courses:");
            for (int i = 0; i < inst.getTeachingCourses().size(); i++) {
                System.out.println((i + 1) + ". " + inst.getTeachingCourses().get(i).getCourseCode());
            }
            choice = InputHandler.getIntInputAsInt("Enter choice: ");
            if (choice < 1 || choice > inst.getTeachingCourses().size()) {
                System.out.println("Invalid selection. Please try again.");
            }
        }
        return inst.getTeachingCourses().get(choice - 1);
    }

}
