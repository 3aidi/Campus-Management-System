package UI;

import utils.InputHandler;
import entities.Assignment;
import entities.Course;
import entities.people.Student;
import services.CourseService;

public class StudentMenu extends AdminMenu {

    private Student student;

    // Method to start the student menu and handle user choices
    public void start(Student student) {
    

        this.student = student;

        while (true) {
            String border = "=".repeat(20);
            System.out.println(border);
            System.out.println(String.format("  HI %s", student.getName()));
            System.out.println(border);
            System.out.println("1. View Your Enrolled Courses");
            System.out.println("2. View Course Details");
            System.out.println("3. Submit Assignment Solution");
            System.out.println("4. View Course Assignments");
            System.out.println("5. View Your GPA");
            System.out.println("6. View Your Messages (" + student.getMessages().size() + " messages)");
            System.out.println("7. View Profile");
            System.out.println("8. Log Out");

            int choice = InputHandler.getIntInput("Enter your choice: ");

            switch (choice) {
                case 1 -> viewAvailableCourses();
                case 2 -> getCourseDetails();
                case 3 -> submitAssignment();
                case 4 -> viewCourseAssignments();
                case 5 -> viewGpa();
                case 6 -> student.readMessages();
                case 7 -> student.viewProfile();
                case 8 -> {
                    System.out.println("Logging out...");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
    
     // Displays a list of available courses using the CourseService.
    protected void viewAvailableCourses() {
        CourseService.viewAvailableCourses(student.getEnrolledCourses());
        waitForUser();
    }

    // Displays the details of a selected course.
    protected void getCourseDetails() {
        Course c = selectCourse(student);
        System.out.println(c.toString());
        waitForUser();
    }

    // Submit an assignment solution
    private void submitAssignment() {
        Course course = selectCourse(student);
        Assignment assignment = selectAssignment(course);
        if (assignment.isOverdue()) {
           System.out.println("This assignment is overdue. You cannot submit it.");
           return;
       }

        String urlSubmission = InputHandler.getURLInput("Send the assignment file URL: ");
        CourseService.submitAssignment(course, student, assignment, urlSubmission);
        System.out.println("Assignment submitted successfully.");
        waitForUser();
    }

    // View all assignments in a selected course
    private void viewCourseAssignments() {
        Course course = selectCourse(student);
        if (course == null) return;

        CourseService.listAssignments(course);
        waitForUser();
    }

    // View student GPA
    private void viewGpa() {
        System.out.println("Your GPA is: " + student.getGPA());
        waitForUser();
    }

    // Select course from student's enrolled courses
    private Course selectCourse(Student s) {
        if (s.getEnrolledCourses().isEmpty()) {
            System.out.println("You are not enrolled in any courses.");
            return null;
        }

        int choice = -1;
        while (choice < 1 || choice > s.getEnrolledCourses().size()) {
            System.out.println("Select one of your courses:");
            for (int i = 0; i < s.getEnrolledCourses().size(); i++) {
                System.out.println((i + 1) + ". " + s.getEnrolledCourses().get(i).getCourseCode());
            }
            choice = InputHandler.getIntInput("Enter choice: ");
            if (choice < 1 || choice > s.getEnrolledCourses().size()) {
                System.out.println("Invalid choice. Please try again.");
            }
        }
        return s.getEnrolledCourses().get(choice - 1);
    }

}
