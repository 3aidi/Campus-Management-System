package services;

import entities.Course;
import entities.people.Student;
import utils.Notifiable;

public class NotificationService {
    public static void notify(Notifiable recipient, String message) {
        if (recipient == null) {
            System.out.println("Cannot send notification: Recipient is null.");
            return;
        }
        if (message == null || message.isEmpty()) {
            System.out.println("Cannot send notification: Message is null or empty.");
            return;
        }
        recipient.receiveNotification(message);
    }

    public static void notifyCourseStudents(Course course, String message) {
        if (course == null) {
            System.out.println("Cannot send notification: Course is null.");
            return;
        }
        if (message == null || message.isEmpty()) {
            System.out.println("Cannot send notification: Message is null or empty.");
            return;
        }
        if (course.getStudents().isEmpty()) {
            System.out.println("No students to notify in " + course.getCourseCode());
            return;
        }
        for (Student student : course.getStudents()) {
            notify(student, message);
        }
    }
}