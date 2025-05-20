package UI;

import entities.Course;
import entities.people.Instructor;
import entities.people.Student;
import java.time.LocalDate;
import services.CourseService;
import services.NotificationService;
import utils.InputHandler;

public class InstructorMenu extends AdminMenu {

    private static final String BORDER = "=".repeat(50);
    private Instructor inst;

    // Method to start the instructor menu and handle user choices
    public void start(Instructor inst) {
    
        this.inst = inst; // Assign the passed instructor

        while (true) {
            System.out.println(BORDER);
            System.out.printf("  WELCOME %s%n", inst.getName().toUpperCase());
            System.out.println(BORDER);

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
        if( course == null ) return; 
        
         Student student = selectStudent();
         if( student == null ) return; 

         CourseService.enrolStudent(course, student);           
    }

    @Override
    protected void dropStudent() {
        Course course = selectCourse(inst);
        if( course == null ) return; 

        Student student = selectStudent(course);
        if( student == null ) return; 

        CourseService.dropStudent(course, student);
        
    }

    private void createAssignment() {
        System.out.println(BORDER);
        System.out.println("  CREATE NEW ASSIGNMENT");
        System.out.println(BORDER);
        
        Course course = selectCourse(inst);
        if( course == null ) return; 

        String title = InputHandler.getNameInput("Set the Assignment title : ");
        String desc = InputHandler.getStringInput("Set the Assignment description: ");
        LocalDate deadline = InputHandler.getDateInput("Set the Assignment deadline (YYYY-MM-DD) : ");
        CourseService.createAssignmentForCourse(course, title, desc, deadline);   
        System.out.println(BORDER);
        System.out.println("  Assignment created successfully.");
        System.out.println(BORDER);
        waitForUser();
    }

    private void viewStudentsAssignments() {
        System.out.println(BORDER);
        System.out.println("  VIEW ASSIGNMENT SUBMISSIONS");
        System.out.println(BORDER);
        
        Course course = selectCourse(inst); 
        if( course == null ) return; 

        CourseService.viewAllAssignmentsSubmittedByStudents(course);
        System.out.println(BORDER);
        waitForUser();
    }

    private void gradeStudent() {
        System.out.println(BORDER);
        System.out.println("  ASSIGN STUDENT GPA");
        System.out.println(BORDER);
        
        Course course = selectCourse(inst);
        if( course == null ) return; 

        Student student = selectStudent(course);
        if( student == null ) return; 

        String gpa = InputHandler.getGpaInput("Set the GPA (0.0 - 4.0): ");
        student.setGPA( Double.parseDouble(gpa) );
        System.out.println(BORDER);
        System.out.printf("  %s's GPA is set to: %.2f%n", student.getName(), student.getGPA());
        System.out.println(BORDER);
        waitForUser();
    }

    private void getCoursesDetails() {
        System.out.println(BORDER);
        System.out.println("  COURSE DETAILS");
        System.out.println(BORDER);
        
        if( inst.getTeachingCourses().isEmpty() ) {
            System.out.println("  No courses are currently assigned to this instructor.");
            System.out.println(BORDER);
            waitForUser();
            return;
        }

        for (Course course : inst.getTeachingCourses()) {
            System.out.println(course);
        }
        System.out.println(BORDER);
        waitForUser();
    }

    @Override
    protected void sendNotificationToStudentOnThePlatform() {
        System.out.println(BORDER);
        System.out.println("  SEND NOTIFICATION TO STUDENT");
        System.out.println(BORDER);
        
        Course course = selectCourse(inst);
        if( course == null ) return; 

        Student student = selectStudent(course);
        if( student == null ) return; 

        String message = InputHandler.getStringInput("Enter notification message: ");
        NotificationService.notify(student, message);
        
        System.out.println(BORDER);
        System.out.printf("  Notification sent to %s%n", student.getName());
        System.out.println(BORDER);
        waitForUser();
    }

    @Override
    protected void sendNotificationToCourseStudentsOnThePlatform() {    
        System.out.println(BORDER);
        System.out.println("  SEND NOTIFICATION TO COURSE");
        System.out.println(BORDER);
        
        Course course = selectCourse(inst);
        if( course == null ) return; 

        String message = InputHandler.getStringInput("Enter announcement message: ");
        NotificationService.notifyCourseStudents(course, message);
        System.out.println(BORDER);
        System.out.printf("  Notification sent to all students in %s%n", course.getCourseCode());
        System.out.println(BORDER);
        waitForUser();
    }

    protected void sendEmailToStudent() {
        System.out.println(BORDER);
        System.out.println("  SEND EMAIL TO STUDENT");
        System.out.println(BORDER);
        
        Course course = selectCourse(inst);
        if( course == null ) return; 

        Student student = selectStudent(course);
        if( student == null ) return; 

        String subject = InputHandler.getStringInput("Enter email subject: ");
        String message = InputHandler.getStringInput("Enter email message: ");
        NotificationService.sendEmail(student, subject, message);
        System.out.println(BORDER);
        System.out.printf("  Email sent to %s%n", student.getName());
        System.out.println(BORDER);
        waitForUser();
    }
    
    @Override
    protected void sendEmailToCourseStudents() {
        System.out.println(BORDER);
        System.out.println("  SEND EMAIL TO COURSE");
        System.out.println(BORDER);
        
        Course course = selectCourse(inst);
        if( course == null ) return; 

        String subject = InputHandler.getStringInput("Enter email subject: ");
        String message = InputHandler.getStringInput("Enter email message: ");
        NotificationService.sendEmailToCourseStudents(course, subject, message);
        System.out.println(BORDER);
        System.out.printf("  Email sent to all students in %s%n", course.getCourseCode());
        System.out.println(BORDER);
        waitForUser();
    }
    
    
    private Course selectCourse(Instructor inst) {
        if (inst.getTeachingCourses().isEmpty()) {
            System.out.println(BORDER);
            System.out.println("  No courses are currently assigned to this instructor.");
            System.out.println(BORDER);
            return null;
        }
        int choice;
        do {
            System.out.println(BORDER);
            System.out.println("  SELECT COURSE");
            System.out.println(BORDER);
            System.out.println("0. Go back to menu");
            int index = 1;
            for (Course course : inst.getTeachingCourses()) {
                System.out.println(index++ + ". " + course.getCourseCode());
            }
            choice = InputHandler.getIntInputAsInt("Enter choice: ");
            if (choice < 0 || choice > inst.getTeachingCourses().size()) {
                System.out.println(BORDER);
                System.out.println("  Invalid selection. Please try again.");
                System.out.println(BORDER);
            }
        } while (choice < 0 || choice > inst.getTeachingCourses().size());

        if (choice == 0) {
            return null;
        }
        return inst.getTeachingCourses().get(choice - 1);
    }

}
