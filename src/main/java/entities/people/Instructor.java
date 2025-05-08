package entities.people;

import entities.Course;
import services.CourseService;
import utils.Notifiable;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents an instructor in the system who can teach courses,
 * assign grades, create assignments, and receive notifications.
 */
public class Instructor extends Person implements Notifiable {

    // List of courses this instructor is currently teaching
    private final List<Course> teachingCourses;
    
      // List of messages the student recived 
    private final List<String> messages;

    // Creates a new instructor with the given ID, name, email, and password
    public Instructor(String id, String name, String email, String password) {
        super(id, name, email, password, "INSTRUCTOR");
        this.teachingCourses = new ArrayList<>();
        this.messages = new ArrayList<>();
    }

    // Returns the list of courses the instructor is teaching
    public List<Course> getTeachingCourses() {
        return new ArrayList<>(teachingCourses);
    }
    
         // Returns the list of  messages  
    public List<String> getMessages() {
        return new ArrayList<>(messages);
    }

    // Creates a new assignment for a course with title, description, and deadline
    public boolean createAssignment(Course course, String title, String desc, LocalDate deadline) {
        if (course != null && title != null && !title.trim().isEmpty() && 
            desc != null && deadline != null && deadline.isAfter(LocalDate.now())) {
            CourseService.createAssignmentForCourse(course, title, desc, deadline);
            return true;
        }
        return false;
    }

    // Adds a course to the instructor's teaching list
    public boolean addTeachingCourse(Course course) {
        if (course != null && !teachingCourses.contains(course)) {
            teachingCourses.add(course);
            return true;
        }
        return false;
    }

    // Removes a course from the instructor's teaching list
    public boolean removeTeachingCourse(Course course) {
        return course != null && teachingCourses.remove(course);
    }

    // Displays the instructor's profile details
    @Override
    public void viewProfile() {
        System.out.println("Instructor Profile:");
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Teaching Courses: " + teachingCourses.size());
    }

    // Returns a string with the instructor's basic info and teaching courses
    @Override
    public String toString() {
        return "Instructor with " + super.toString() + " | Courses: " + teachingCourses;
    }

    // Receives a notification and prints it to the console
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
   
}
