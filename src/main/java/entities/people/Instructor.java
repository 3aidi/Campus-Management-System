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

    // List of courses this instructor is currently teaching
    private final List<Course> teachingCourses;

    // List of messages the instructor received
    private final List<String> messages;

    // ------------------ Constructor ------------------

    /**
     * Creates a new instructor with the given ID, name, email, and password
     */
    public Instructor(String id, String name, String email, String password) {
        super(id, name, email, password);
        this.teachingCourses = new ArrayList<>();
        this.messages = new ArrayList<>();
    }

    // ------------------ Getters ------------------

    public List<Course> getTeachingCourses() {
        return new ArrayList<>(teachingCourses);
    }

    public List<String> getMessages() {
        return new ArrayList<>(messages);
    }

    // ------------------ Profile ------------------

    @Override
    public void viewProfile() {
        System.out.println("Instructor Profile:");
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Teaching Courses: " + teachingCourses.size());
    }

    // ------------------ Notifications ------------------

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
        return "Instructor with " + super.toString() +
               " | Courses: " + (teachingCourses.isEmpty() ? "no assigned courses yet" : teachingCourses);
    }
}
