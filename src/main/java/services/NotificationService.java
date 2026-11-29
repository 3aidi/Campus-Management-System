package services;

import UI.AdminMenu;
import entities.Course;
import entities.people.*;
import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.ArrayList;
import java.util.Properties;
import utils.Notifiable;

public final class NotificationService {

    private NotificationService() {}

    private static final String BORDER = "=".repeat(50);
    // Credentials are read from the environment, never committed to the repository.
    // Set VSCMS_EMAIL_FROM (the sending Gmail address) and VSCMS_EMAIL_PASSWORD
    // (a Gmail app password) before sending mail.
    private static final String EMAIL_FROM = System.getenv().getOrDefault("VSCMS_EMAIL_FROM", "");
    private static final String EMAIL_PASSWORD = System.getenv().getOrDefault("VSCMS_EMAIL_PASSWORD", "");

    // Notify a single recipient with a message
    public static void notify(Notifiable recipient, String message) {
        recipient.receiveNotification(message);
    }
    
    

    // Notify all students enrolled in a specific course
    public static void notifyCourseStudents(Course course, String message) {
        System.out.println(BORDER);
        System.out.println("COURSE NOTIFICATION");
        System.out.println(BORDER);
        System.out.printf("Course: %s%n", course.getCourseName());
        System.out.println(BORDER);

        if (course.getStudents().isEmpty()) {
            System.out.println("No students to notify in this course.");
            System.out.println(BORDER);
            return;
        }

        System.out.printf("Sending notification to %d students:%n", course.getStudents().size());
        for (Student student : course.getStudents()) {
            notify(student, message);
            System.out.printf("• Notified: %s (%s)%n", student.getName(), student.getEmail());
        }
        System.out.println(BORDER);
    }
    
    
    
    // Notify all users 
    public static void notifyAllUsers(String message) {   
        System.out.println(BORDER);
        System.out.println("SYSTEM-WIDE NOTIFICATION");
        System.out.println(BORDER);

        ArrayList<Person> allUsers = new ArrayList<>();
        allUsers.addAll(AdminMenu.getStudentsMap().values());
        allUsers.addAll(AdminMenu.getInstructorsMap().values());

        if (allUsers.isEmpty()) {
            System.out.println("No users in the system to notify.");
            System.out.println(BORDER);
            return;
        }

        System.out.printf("Sending notification to %d users:%n", allUsers.size());
        for (Person person : allUsers) {
            notify((Notifiable) person, message);
            System.out.printf("• Notified: %s (%s)%n", person.getName(), person.getEmail());
        }
        System.out.println(BORDER);
    }
    
    
    
    //send an email message for one user 
    public static void sendEmail( Person recipient , String subject, String messageText) {
        System.out.println(BORDER);
        System.out.println("SENDING EMAIL");
        System.out.println(BORDER);
        System.out.printf("To: %s%n", recipient.getEmail());
        System.out.printf("Subject: %s%n", subject);
        System.out.println(BORDER);
        if (EMAIL_FROM.isEmpty() || EMAIL_PASSWORD.isEmpty()) {
            System.out.println("✗ Email not sent: set VSCMS_EMAIL_FROM and VSCMS_EMAIL_PASSWORD first.");
            System.out.println(BORDER);
            return;
        }


        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(EMAIL_FROM, EMAIL_PASSWORD);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(EMAIL_FROM));
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(recipient.getEmail()));
            message.setSubject(subject);
            message.setText(messageText);
            Transport.send(message);
            System.out.println("✓ Email sent successfully");
        } catch (MessagingException e) {
            System.out.println("✗ Failed to send email");
            System.out.println("  Error: " + e.getMessage());
        }
        System.out.println(BORDER);
    }
      
    
    //send an email message for whole course students 
     public static void sendEmailToCourseStudents(Course course , String subject, String messageText ){
         System.out.println(BORDER);
         System.out.println("COURSE EMAIL NOTIFICATION");
         System.out.println(BORDER);
         System.out.printf("Course: %s%n", course.getCourseName());
         System.out.printf("Subject: %s%n", subject);
         System.out.println(BORDER);

         if (course.getStudents().isEmpty()) {
            System.out.println("No students to email in this course.");
            System.out.println(BORDER);
            return;
            }

            System.out.printf("Sending email to %d students:%n", course.getStudents().size());
            for (Student student : course.getStudents()) {
                sendEmail(student, subject ,messageText );
            }   
         }

     
    // Send an email message for all users (both students and instructors)
    public static void sendEmailToAllUsers(String subject, String messageText) {
        System.out.println(BORDER);
        System.out.println("SYSTEM-WIDE EMAIL NOTIFICATION");
        System.out.println(BORDER);
        System.out.printf("Subject: %s%n", subject);
        System.out.println(BORDER);

        ArrayList<Person> allUsers = new ArrayList<>();
        allUsers.addAll(AdminMenu.getStudentsMap().values());
        allUsers.addAll(AdminMenu.getInstructorsMap().values());

        if (allUsers.isEmpty()) {
            System.out.println("No users in the system to email.");
            System.out.println(BORDER);
            return;
        }

        System.out.printf("Sending email to %d users:%n", allUsers.size());
        for (Person person : allUsers) {
            sendEmail( person, subject, messageText);
        }
        System.out.println(BORDER);
    }

}
