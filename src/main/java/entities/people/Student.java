package entities.people;

import entities.AssignmentSubmission;
import entities.Course;
import utils.Notifiable;

import java.util.ArrayList;

/**
 * Represents a student in the system.
 * A student can register for courses, view and submit assignments,
 * and receive notifications.
 */
public class Student extends Person implements Notifiable {

    // List of courses the student is currently enrolled in
    private final ArrayList<Course> enrolledCourses  ;
    
      // List of messages the student recived 
    private final ArrayList<String> messages = new ArrayList<>();


    // List of assignments submitted by the student
    private ArrayList<AssignmentSubmission> submittedAssignments  ;

    // Student's GPA value
    private double GPA;

    // Academic level of the student (e.g., 1 = First Year)
    private int level;

    // Creates a student with the specified ID, name, email, and academic level
    public Student(String id, String name, String email, int level) {
        super(id, name, email);
        this.level = level;
        this.enrolledCourses = new ArrayList<>();
        this.submittedAssignments = new ArrayList<>();
        this.GPA = 0.0;
    }

    
     // Returns the list of enrolled courses
    public ArrayList<Course> getEnrolledCourses() {
        return enrolledCourses;
    }
    
     // Returns the list of  messages  
    public ArrayList<String> getMessages() {
        return messages;
    }

    // Returns the current GPA
    public double getGPA() {
        return GPA;
    }

    // Sets the GPA value
    public void setGPA(double gpa) {
        this.GPA = gpa;
    }

    // Returns the academic level of the student
    public int getLevel() {
        return level;
    }

    // Updates the academic level
    public void setLevel(int lvl) {
        this.level = lvl;
    }

    // Returns the list of assignments submitted by the student
    public ArrayList<AssignmentSubmission> getSubmittedAssignments() {
        return submittedAssignments;
    }
    // Submits an assignment if it hasn't already been submitted
    public void submitAssignment(AssignmentSubmission as) {
        if (!submittedAssignments.contains(as)) {
            submittedAssignments.add(as);
        }
    }
    
    // Displays the student's profile information
    @Override
    public void viewProfile() {
        System.out.println(this.toString());
    }

    // Handles notifications sent to the student
    @Override
   public void receiveNotification(String message) {
    messages.add(message);
}
   
   
    @Override
   public void readMessages() {
    if (messages.isEmpty()) {
        System.out.println("No messages.");
    } else {
        System.out.println("Messages for " + getName() + ":");
        for (String msg : messages) {
            System.out.println( msg);
        }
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

   
}
