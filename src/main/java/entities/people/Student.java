package entities.people;

import entities.AssignmentSubmission;
import entities.Course;
import utils.Notifiable;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a student in the system.
 * A student can register for courses, view and submit assignments,
 * and receive notifications.
 */
public class Student extends Person implements Notifiable {

    // List of courses the student is currently enrolled in
    private final List<Course> enrolledCourses;
    
    // List of messages the student recived 
    private final List<String> messages;

    // List of assignments submitted by the student
    private final List<AssignmentSubmission> submittedAssignments;

    // Student's GPA value
    private double GPA;

    // Academic level of the student (e.g., 1 = First Year)
    private int level;

    // Creates a student with the specified ID, name, email, and academic level
    public Student(String id, String name, String email, String password, int level) {
        super(id, name, email, password, "STUDENT");
        this.level = level;
        this.enrolledCourses = new ArrayList<>();
        this.submittedAssignments = new ArrayList<>();
        this.messages = new ArrayList<>();
        this.GPA = 0.0;
    }

    // Returns the list of enrolled courses
    public List<Course> getEnrolledCourses() {
        return new ArrayList<>(enrolledCourses);
    }
    
    // Returns the list of  messages  
    public List<String> getMessages() {
        return new ArrayList<>(messages);
    }

    // Returns the current GPA
    public double getGPA() {
        return GPA;
    }

    // Sets the GPA value
    public void setGPA(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.GPA = gpa;
        }
    }

    // Returns the academic level of the student
    public int getLevel() {
        return level;
    }

    // Updates the academic level
    public void setLevel(int level) {
        if (level >= 1 && level <= 7) {
            this.level = level;
        }
    }

    // Returns the list of assignments submitted by the student
    public List<AssignmentSubmission> getSubmittedAssignments() {
        return new ArrayList<>(submittedAssignments);
    }

    // Submits an assignment if it hasn't already been submitted
    public boolean submitAssignment(AssignmentSubmission submission) {
        if (submission != null && !submittedAssignments.contains(submission)) {
            submittedAssignments.add(submission);
            return true;
        }
        return false;
    }
    
    // Displays the student's profile information
    @Override
    public void viewProfile() {
        System.out.println("Student Profile:");
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Level: " + level);
        System.out.println("GPA: " + String.format("%.2f", GPA));
        System.out.println("Enrolled Courses: " + enrolledCourses.size());
    }

    // Handles notifications sent to the student
    @Override
    public void receiveNotification(String message) {
        if (message != null && !message.trim().isEmpty()) {
            messages.add(message);
        }
    }
   
    @Override
    public void readMessages() {
        if (messages.isEmpty()) {
            System.out.println("No messages.");
        } else {
            System.out.println("Messages for " + getName() + ":");
            messages.forEach(System.out::println);
        }
    }

    // Returns a string representation of the student's details
    @Override
    public String toString() {
        String[] levelNames = {
            "", "First Year", "Second Year", "Third Year",
            "Fourth Year", "Fifth Year", "Sixth Year", "Seventh Year"
        };

        return "Student with " + super.toString() +
               "\n| Level: " + levelNames[level] +
               "\n| GPA: " + String.format("%.2f", GPA) +
               "\n| Courses: " + (enrolledCourses.isEmpty() ? "no enrolled courses yet" : enrolledCourses);
    }

    public boolean enrollInCourse(Course course) {
        if (course != null && !enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
            return true;
        }
        return false;
    }

    public boolean dropCourse(Course course) {
        return course != null && enrolledCourses.remove(course);
    }
}
