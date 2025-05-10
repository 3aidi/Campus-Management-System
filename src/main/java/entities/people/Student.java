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

    // List of messages the student received
    private final List<String> messages;

    // List of assignments submitted by the student
    private final List<AssignmentSubmission> submittedAssignments;

    // Student's GPA value
    private double GPA;

    // Academic level of the student (e.g., 1 = First Year)
    private int level;

    // Constructor: Creates a student with the specified ID, name, email, and academic level
    public Student(String id, String name, String email, String password, int level) {
        super(id, name, email, password);
        this.level = level;
        this.enrolledCourses = new ArrayList<>();
        this.submittedAssignments = new ArrayList<>();
        this.messages = new ArrayList<>();
        this.GPA = 0.0;
    }

    // ------------------ Getters ------------------

    public List<Course> getEnrolledCourses() {
        return new ArrayList<>(enrolledCourses);
    }

    public List<String> getMessages() {
        return new ArrayList<>(messages);
    }

    public double getGPA() {
        return GPA;
    }

    public int getLevel() {
        return level;
    }

    public List<AssignmentSubmission> getSubmittedAssignments() {
        return new ArrayList<>(submittedAssignments);
    }

    // ------------------ Setters ------------------

    public void setGPA(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.GPA = gpa;
        }
    }

    public void setLevel(int level) {
        if (level >= 1 && level <= 7) {
            this.level = level;
        }
    }

    // ------------------ Enrollment Actions ------------------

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

    // ------------------ Profile & Notifications ------------------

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

    // ------------------ String Representation ------------------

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
}
