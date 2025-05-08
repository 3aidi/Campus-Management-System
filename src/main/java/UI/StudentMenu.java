package UI;

import utils.InputHandler;
import entities.Assignment;
import entities.Course;
import entities.people.Student;
import services.CourseService;

public class StudentMenu extends AdminMenu {

    private Student student;

    // Method to start the student menu and handle user choices
    @Override
    public void start() {
        student = selectStudent();
        if (student == null) {
            System.out.println("Cannot proceed without selecting a student.");
            return;
        }
        while (true) {
            String border = "=".repeat(20);
            System.out.println(border);
            System.out.println("  STUDENT MENU");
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
                case 1 -> viewAvailableCourses();   // View available courses
                case 2 -> getCourseDetails();      // Get details of a selected course
                case 3 -> submitAssignment();      // Submit assignment solution
                case 4 -> viewCourseAssignments(); // View course assignments
                case 5 -> viewGpa();               // View the student's GPA
                case 6 -> student.readMessages();// View the student's messages
                case 7 -> student.viewProfile();   // View the student's profile
                case 8 -> {
                    System.out.println("Logging out...");
                    return;  // Log out of the student menu
                }
                default -> System.out.println("Invalid choice."); // Handle invalid input
            }
        }
    }

    // Method to submit an assignment solution
    private void submitAssignment() {
        Course course = selectCourse(student); // Select the course for assignment submission
        Assignment assignment = selectAssignment(course); // Select the assignment to submit
        if (assignment == null) return;
        String urlSubmission = InputHandler.getURLInput("Send the assignment file URL: "); // Get the assignment file URL
        CourseService.submitAssignment(course, student, assignment, urlSubmission); // Submit the assignment
    }

    // Method to view all assignments for a selected course
    private void viewCourseAssignments() {
        Course c = selectCourse(student); // Select the course to view assignments
        CourseService.listAssignments(c); // List assignments for the selected course
    }

    // Method to view the student's GPA
    private void viewGpa() {
        System.out.println("Your GPA is: " + student.getGPA()); // Display the student's GPA
    }
    
     // Method to select a course from the student enrolled courses list
    protected Course selectCourse(Student s) {
    if (s.getEnrolledCourses().isEmpty()) {
        System.out.println("No courses available for this instructor.");
        return null;
    }
    int choice = -1;
    while (choice < 1 || choice > s.getEnrolledCourses().size()) {
        System.out.println("Select one of your courses:");
        for (int i = 0; i < s.getEnrolledCourses().size() ; i++) {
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
