package entities.people;

import entities.Course;
import utils.Notifiable;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents an instructor in the system who can teach courses,
 * assign grades, create assignments, and receive notifications.
 */
public class Instructor extends Person implements Notifiable {
    private static final String BORDER = "=".repeat(50);

    // List of courses this instructor is currently teaching
    private final List<Course> teachingCourses;

    // List of messages the instructor received
    private final List<String> messages;


    public Instructor(String id, String name, String email, String password) {
        super(id, name, email, password);
        this.teachingCourses = new ArrayList<>();
        this.messages = new ArrayList<>();
    }

 
    public List<Course> getTeachingCourses() {
        return teachingCourses;
    }


    public List<String> getMessages() {
        return messages;
    }

 
    @Override
    public void viewProfile() {
        System.out.println(BORDER);
        System.out.println("  INSTRUCTOR PROFILE");
        System.out.println(BORDER);
        System.out.printf("ID: %s%n", getId());
        System.out.printf("Name: %s%n", getName());
        System.out.printf("Email: %s%n", getEmail());
        System.out.println(BORDER);
        
        System.out.println("Teaching Courses:");
        if (teachingCourses.isEmpty()) {
            System.out.println("  No courses assigned yet");
        } else {
            for (Course course : teachingCourses) {
                System.out.printf("  • %s (%s)%n", course.getCourseName(), course.getCourseCode());
            }
        }
        System.out.println(BORDER);
    }

  
    @Override
    public void receiveNotification(String message) {
        if (message != null && !message.trim().isEmpty()) {
            messages.add(message);
        }
    }

    /**
     * Displays all messages received by the instructor in a formatted way.
     * Shows a message if no messages are available.
     */
    @Override
    public void readMessages() {
        System.out.println(BORDER);
        System.out.println("  MESSAGES");
        System.out.println(BORDER);
        
        if (messages.isEmpty()) {
            System.out.println("No messages available.");
        } else {
            System.out.printf("Messages for %s:%n", getName());
            System.out.println(BORDER);
            for (int i = 0; i < messages.size(); i++) {
                System.out.printf("%d. %s%n", i + 1, messages.get(i));
            }
        }
        System.out.println(BORDER);
    }
}
