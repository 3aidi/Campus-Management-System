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
        if (inst == null) {
            System.out.println("Cannot proceed without selecting an Instructor.");
            return;
        }
        this.inst = inst; // Assign the passed instructor

        while (true) {
            String border = "=".repeat(20);
            System.out.println(border);
            System.out.println(String.format("  HI %s", inst.getName()));
            System.out.println(border);

            // Display menu options
            System.out.println("1. Enroll Student in Your Course");
            System.out.println("2. Drop Student from Your Course");
            System.out.println("3. View Your Course Details");
            System.out.println("4. Assign Student GPA");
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
                case 1 -> enrollStudent();
                case 2 -> dropStudent();
                case 3 -> getCoursesDetails();
                case 4 -> gradeStudent();
                case 5 -> sendNotificationToStudent();
                case 6 -> sendNotificationToCourseStudents();
                case 7 -> scheduleRoom();
                case 8 -> unreserveRoom();
                case 9 -> createAssignment();
                case 10 -> viewStudentsAssignments();
                case 11 -> {
                    inst.readMessages();
                    waitForUser();
                }
                case 12 -> {
                    inst.viewProfile();
                    waitForUser();
                }
                case 13 -> {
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
        if (course == null) return;

        Student student = selectStudent(course);
        if (student == null) return;

        CourseService.enrolStudent(course, student);
        System.out.println("Enrolled " + student.getName() + " in " + course.getCourseCode());
        waitForUser();
    }

    @Override
    protected void dropStudent() {
        Course course = selectCourse(inst);
        if (course == null) return;

        Student student = selectStudent(course);
        if (student == null) return;

        CourseService.dropStudent(course, student);
        System.out.println("Dropped " + student.getName() + " from " + course.getCourseCode());
        waitForUser();
    }

    @Override
    protected void sendNotificationToStudent() {
        Course course = selectCourse(inst);
        if (course == null) return;

        Student student = selectStudent(course);
        if (student == null) return;

        String message = InputHandler.getStringInput("Enter notification message: ");
        NotificationService.notify(student, message);
        System.out.println("Notification sent to " + student.getName());
        waitForUser();
    }

    @Override
    protected void sendNotificationToCourseStudents() {
        Course course = selectCourse(inst);
        if (course == null) return;

        String message = InputHandler.getStringInput("Enter announcement message: ");
        NotificationService.notifyCourseStudents(course, message);
        System.out.println("Notification sent to all students in " + course.getCourseCode());
        waitForUser();
    }

    protected void createAssignment() {
        Course course = selectCourse(inst);
        if (course == null) return;

        String title = InputHandler.getNameInput("Set the Assignment title: ");
        String desc = InputHandler.getStringInput("Set the Assignment description: ");
        LocalDate deadline = InputHandler.getDateInput("Set the Assignment deadline: ");

        CourseService.createAssignmentForCourse(course, title, desc, deadline);
        System.out.println("Assignment created successfully.");
        waitForUser();
    }

    protected void gradeStudent() {
        Course course = selectCourse(inst);
        if (course == null) return;

        Student student = selectStudent(course);
        if (student == null) return;

        String gpa = InputHandler.getGpaInput("Set the GPA: ");
        double gg = Double.parseDouble(gpa);
        student.setGPA(gg);

        System.out.println(student.getName() + " GPA is set to: " + student.getGPA());
        waitForUser();
    }

    protected void getCoursesDetails() {
        Course course = selectCourse(inst);
        if (course == null) return;

        System.out.println(course);
        waitForUser();
    }

    protected void viewStudentsAssignments() {
        Course course = selectCourse(inst); // Fixed: use instructor-specific selection
        if (course == null) return;

        CourseService.viewAllAssignmentsSubmittedByStudents(course);
        waitForUser();
    }

    protected Student selectStudent(Course course) {
        if (course.getStudents().isEmpty()) {
            System.out.println("No students available.");
            return null;
        }
        System.out.println("Select a student:");
        for (int i = 0; i < course.getStudents().size(); i++) {
            System.out.println((i + 1) + ". " + course.getStudents().get(i).getName());
        }

        int choice = InputHandler.getIntInput("Enter choice: ");
        return (choice > 0 && choice <= course.getStudents().size())
                ? course.getStudents().get(choice - 1)
                : null;
    }

    // Pause for user to press Enter
    private void waitForUser() {
        System.out.print("Press Enter to continue...");
        InputHandler.getStringInput("");
    }
}
