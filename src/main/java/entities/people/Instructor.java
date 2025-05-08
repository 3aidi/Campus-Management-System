package entities.people;

import entities.Course;
import services.CourseService;
import utils.Notifiable;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Represents an instructor in the system who can teach courses,
 * assign grades, create assignments, and receive notifications.
 */
public class Instructor extends Person implements Notifiable {

    // List of courses this instructor is currently teaching
    private final ArrayList<Course> teachingCourses = new ArrayList<>();
    
      // List of messages the student recived 
    private final ArrayList<String> messages = new ArrayList<>();

    // Creates a new instructor with the given ID, name, and email
    public Instructor(String id, String name, String email) {
        super(id, name, email);
    }

    // Returns the list of courses the instructor is teaching
    public ArrayList<Course> getTeachingCourses() {
        return teachingCourses;
    }
    
         // Returns the list of  messages  
    public ArrayList<String> getMessages() {
        return messages;
    }

    // Creates a new assignment for a course with title, description, and deadline
    public void createAssignment(Course course, String title, String desc, LocalDate deadline) {
        CourseService.createAssignmentForCourse(course, title, desc, deadline);
    }


    // Displays the instructor's profile details
    @Override
    public void viewProfile() {
        System.out.println(this.toString());
    }

    // Returns a string with the instructor’s basic info and teaching courses
    @Override
    public String toString() {
        return "Instructor with " + super.toString() + " | Courses: " + teachingCourses;
    }

    // Receives a notification and prints it to the console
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
   
}
