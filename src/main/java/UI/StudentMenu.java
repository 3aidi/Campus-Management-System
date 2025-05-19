package UI;

import utils.InputHandler;
import entities.Assignment;
import entities.Course;
import entities.people.Student;
import services.CourseService;

public class StudentMenu extends AdminMenu {
    private static final String BORDER = "=".repeat(50);
    private static final String MENU_BORDER = "=".repeat(30);
    
    private Student student;

    public void start(Student student) {
        this.student = student;

        while (true) {
            System.out.println(MENU_BORDER);
            System.out.printf("  WELCOME %s%n", student.getName().toUpperCase());
            System.out.println(MENU_BORDER);
            
            System.out.println("1.  View Enrolled Courses");     
            System.out.println("2.  Submit Assignment Solution");
            System.out.println("3.  View Course Assignments");
            System.out.println("4.  View Current GPA");
            System.out.printf("5.  View Messages (%d unread)%n", student.getMessages().size());
            System.out.println("6.  View Profile Information");
            System.out.println("7.  Log Out");  
            System.out.println(MENU_BORDER);

            int choice = InputHandler.getIntInputAsInt("Enter your choice: ");

            switch (choice) {
                case 1 -> viewEnrolledCourses();
                case 2 -> submitAssignment();
                case 3 -> viewCourseAssignments();
                case 4 -> viewGpa();
                case 5 -> student.readMessages();
                case 6 -> student.viewProfile();
                case 7 -> {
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
    
    /**
     * Displays a list of courses the student is enrolled in.
     */
    protected void viewEnrolledCourses() {
        System.out.println(BORDER);
        System.out.println("  ENROLLED COURSES");
        System.out.println(BORDER);
        CourseService.viewAvailableCourses(student.getEnrolledCourses());
        System.out.println(BORDER);
        waitForUser();
    }
   
    /**
     * Handles the submission of an assignment solution.
     */
    private void submitAssignment() {
        System.out.println(BORDER);
        System.out.println("  SUBMIT ASSIGNMENT");
        System.out.println(BORDER);
        
        Course course = selectCourse(student);
        if( course == null ) return; 

        Assignment assignment = selectAssignment(course);
        if( assignment == null ) return; 

        if (assignment.isOverdue()) {
            System.out.println(BORDER);
            System.out.println("  Error: This assignment is overdue. Submission is no longer possible.");
            System.out.println(BORDER);
            waitForUser();
            return;
        }

        String urlSubmission = InputHandler.getURLInput("Enter the assignment file URL: ");
        CourseService.submitAssignment(course, student, assignment, urlSubmission);
        System.out.println(BORDER);
        System.out.println("  Success: Assignment has been successfully submitted.");
        System.out.println(BORDER);
        waitForUser();
    }

    /**
     * Displays all assignments for a selected course.
     */
    private void viewCourseAssignments() {
        Course course = selectCourse(student);
        if (course == null) {
            System.out.println(BORDER);
            System.out.println("  Error: No course selected.");
            System.out.println(BORDER);
            return;
        }

        System.out.println(BORDER);
        System.out.println("  COURSE ASSIGNMENTS");
        System.out.println(BORDER);
        CourseService.listAssignments(course);
        System.out.println(BORDER);
        waitForUser();
    }

    /**
     * Displays the student's current GPA.
     */
    private void viewGpa() {
        System.out.println(BORDER);
        System.out.println("  GPA INFORMATION");
        System.out.println(BORDER);
        System.out.printf("Your current GPA is: %.2f%n", student.getGPA());
        System.out.println(BORDER);
        waitForUser();
    }

    // Prompts the student to select a course from their enrolled courses.
    // Returns null if no courses are available.
    private Course selectCourse(Student student) {
        if (student.getEnrolledCourses().isEmpty()) {
            System.out.println(BORDER);
            System.out.println("  Error: You are not currently enrolled in any courses.");
            System.out.println(BORDER);
            return null;
        }

        System.out.println(BORDER);
        System.out.println("  SELECT COURSE");
        System.out.println(BORDER);
        System.out.printf("You are enrolled in %d courses:%n", student.getEnrolledCourses().size());
        System.out.println(BORDER);
        
        int choice;
        do {
            System.out.println("0. Go back to menu");
            int index = 1;
            for (Course course : student.getEnrolledCourses()) {
                System.out.printf("%d. %s - %s%n",
                    index++,
                    course.getCourseCode(),
                    course.getCourseName());
            }
            System.out.println(BORDER);
            choice = InputHandler.getIntInputAsInt("Enter your choice: ");

            if (choice < 0 || choice > student.getEnrolledCourses().size()) {
                System.out.println(BORDER);
                System.out.println("  Error: Invalid selection. Please try again.");
                System.out.println(BORDER);
            }
            
        } while (choice < 0 || choice > student.getEnrolledCourses().size());

        if (choice == 0) {
            return null;
        }
        return student.getEnrolledCourses().get(choice - 1);
    }

    // Prompts the student to select an assignment from a course.
    // Returns null if no assignments are available.
    private Assignment selectAssignment(Course course) {
        if (course.getAssignments().isEmpty()) {
            System.out.println(BORDER);
            System.out.println("  Error: No assignments are available for this course.");
            System.out.println(BORDER);
            return null;
        }

        System.out.println(BORDER);
        System.out.println("  SELECT ASSIGNMENT");
        System.out.println(BORDER);
        System.out.printf("Available assignments for %s:%n", course.getCourseCode());
        System.out.println(BORDER);
        
        int choice;
        do {
            System.out.println("0. Go back to menu");
            int index = 1;
            for (Assignment assignment : course.getAssignments()) {
                System.out.printf("%d. %s%n", index++, assignment.getTitle());
                System.out.printf("   Description: %s%n", assignment.getDescription());
                System.out.printf("   Deadline: %s%n", assignment.getDeadline());
                System.out.printf("   Status: %s%n", assignment.isOverdue() ? "Overdue" : "Active");
                System.out.println(BORDER);
            }
            choice = InputHandler.getIntInputAsInt("Enter your choice: ");
            if (choice < 0 || choice > course.getAssignments().size()) {
                System.out.println(BORDER);
                System.out.println("  Error: Invalid choice. Please try again.");
                System.out.println(BORDER);
            }
        } while (choice < 0 || choice > course.getAssignments().size());

        if (choice == 0) {
            return null;
        }
        return course.getAssignments().get(choice - 1);
    }
}
