package services;

import UI.AdminMenu;
import entities.Course;
import entities.people.*;
import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.ArrayList;
import java.util.Properties;
import utils.Notifiable;

public class NotificationService {

    // Notify a single recipient with a message
    public static void notify(Notifiable recipient, String message) {
        recipient.receiveNotification(message);
    }
    
    

    // Notify all students enrolled in a specific course
    public static void notifyCourseStudents(Course course, String message) {
        if (course.getStudents().isEmpty()) {
            System.out.println("No students to notify in course " + course.getCourseCode());
            return;
        }

        for (Student student : course.getStudents()) {
            notify(student, message);
        }
    }
    
    
    
    // Notify all users 
    public static void notifyAllUsers(String message) {   
        ArrayList<Person> allUsers = new ArrayList<>();
        allUsers.addAll(AdminMenu.getStudentsMap().values());
        allUsers.addAll(AdminMenu.getInstructorsMap().values());

        if (allUsers.isEmpty()) {
            System.out.println("No users in the system to notify.");
            return;
        }

        for (Person person :allUsers ) {
            notify( (Notifiable) person , message);
        }
    }
    
    
    
    //send an email message for one user 
    public static void sendEmail( Notifiable recipient , String subject, String messageText) {
        final String from = "elaidimoney@gmail.com"; 
        final String password = "tlkq arod dfzf wuhl"; // app-specific password (not your Gmail password)

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(from, password);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(from));
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(recipient.getEmail()));
            message.setSubject(subject);
            message.setText(messageText);
            Transport.send(message);
            System.out.println("Email sent successfully to "+ recipient.getEmail());
        } catch (MessagingException e) {
                     System.out.println("Failed to send the email to " + recipient.getEmail() + ".  Check the recipient's mail.");

        }
    }
    
    
    
    //send an email message for whole course students 
     public static void sendEmailToCourseStudents(Course course , String subject, String messageText ){
         if (course.getStudents().isEmpty()) {
            System.out.println("No students to notify in course " + course.getCourseCode());
            return;
            }

            for (Student student : course.getStudents()) {
                sendEmail(student, subject ,messageText );
            }   
         }

     
    // Send an email message for all users (both students and instructors)
    public static void sendEmailToAllUsers(String subject, String messageText) {
        ArrayList<Person> allUsers = new ArrayList<>();
        allUsers.addAll(AdminMenu.getStudentsMap().values());
        allUsers.addAll(AdminMenu.getInstructorsMap().values());

        if (allUsers.isEmpty()) {
            System.out.println("No users in the system to notify.");
            return;
        }

        for (Person person : allUsers) {
            sendEmail((Notifiable) person, subject, messageText);
        }
    }

}
