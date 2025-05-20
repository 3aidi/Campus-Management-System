package entities.people;

import entities.Assignment;
import entities.AssignmentSubmission;
import entities.Course;
import utils.Notifiable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Represents a student in the system.
 * A student can register for courses, view and submit assignments,
 * and receive notifications.
 */
public class Student extends Person implements Notifiable {

    // List of courses the student is currently enrolled in
    private final ArrayList<Course> enrolledCourses;

    // List of messages the student received
    private final ArrayList<String> messages;

    // Map of assignments to their submissions
    private final HashMap<Assignment, AssignmentSubmission> submittedAssignments;

    // Student's GPA value
    private double GPA;

    // Academic level of the student (e.g., 1 = First Year)
    private int level;
    String[] levelNames = { "", "First Year", "Second Year", "Third Year", "Fourth Year", "Fifth Year", "Sixth Year", "Seventh Year" };

    public Student(String id, String name, String email, String password, int level) {
        super(id, name, email, password);
        this.level = level;
        this.enrolledCourses = new ArrayList<>();
        this.submittedAssignments = new HashMap<>();
        this.messages = new ArrayList<>();
        this.GPA = 0.0;
    }

    // ------------------ Getters ------------------

    public ArrayList<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    public List<String> getMessages() {
        return messages;
    }

    public double getGPA() {
        return GPA;
    }

    public int getLevel() {
        return level;
    }

    public HashMap<Assignment, AssignmentSubmission> getSubmittedAssignments() {
        return submittedAssignments;
    }

    public AssignmentSubmission getSubmissionForAssignment(Assignment assignment) {
        return submittedAssignments.get(assignment);
    }

    public boolean hasSubmittedAssignment(Assignment assignment) {
        return submittedAssignments.containsKey(assignment);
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
        System.out.println("Student Profile Information:");
        System.out.println("Student ID: " + getId());
        System.out.println("Full Name: " + getName());
        System.out.println("Email Address: " + getEmail());
        System.out.println("Academic Level: " + levelNames[level]);
        System.out.println("Current GPA: " + String.format("%.2f", GPA));
        System.out.println("Enrolled Courses: " + (enrolledCourses.isEmpty() ? "no enrolled courses yet" : enrolledCourses));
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
            System.out.println("No messages are currently available.");
        } else {
            System.out.println("Messages for " + getName() + ":");
            for (String message : messages) {
                System.out.println(message);
            }
        }
    }

}
