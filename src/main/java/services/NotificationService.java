package services;

import entities.Course;
import entities.people.Student;
import utils.Notifiable;

public class NotificationService {

    // Notify a single recipient with a message
    public static void notify(Notifiable recipient, String message) {
        if (message == null || message.isEmpty()) {
            System.out.println("Cannot send notification: Message is null or empty.");
            return;
        }
        recipient.receiveNotification(message);
    }

    // Notify all students enrolled in a specific course
    public static void notifyCourseStudents(Course course, String message) {
        if (message == null || message.isEmpty()) {
            System.out.println("Cannot send notification: Message is null or empty.");
            return;
        }

        if (course.getStudents().isEmpty()) {
            System.out.println("No students to notify in course " + course.getCourseCode());
            return;
        }

        for (Student student : course.getStudents()) {
            notify(student, message);
        }
    }
}
