package utils;

import entities.people.*;
import entities.Course;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Map;
import java.util.ArrayList;

public  class InputValidator {

    private InputValidator() {}

    // Checks if a string is valid (not null or empty)
    public static boolean isValidString(String input) {
        if (input == null || input.trim().isEmpty()) {
            System.out.println("Invalid input: The value cannot be empty or null.");
            return false;
        }
        return true;
    }

    // Checks if a string contains only numbers (0-9)
    public static boolean isNumeric(String input) {
        if (!isValidString(input)) {
            return false;
        }
        if (!input.matches("\\d+")) {
            System.out.println("Invalid input: The value must contain only numeric digits (0-9).");
            return false;
        }
        return true;
    }

    // Validates if the login email has a correct format 
    public static boolean isValidEmail(String email) {
        String emailRegex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        if (!email.matches(emailRegex)) {
            System.out.println("Invalid email format. Please use the format: user@example.com");
            return false;
        }
        return true;
    }

    // Validates if the email that admin set for each member has a correct format and is unique
    public static  boolean isUniqueEmail(String email, Map<String, User> UsersMaps) {
        if (UsersMaps.containsKey(email)) {
            System.out.println("This email address is already registered. Please use a different email address.");
            return false;
        }
        return true;
    }


    // Checks if a string contains only letters and spaces TO USE FOR NAMES 
    public static boolean isLettersOnly(String input) {
        if (!isValidString(input)) {
            return false;
        }
        if (!input.matches("[a-zA-Z\\s]+")) {
            System.out.println("Invalid input: The value must contain only alphabetic characters (a-z, A-Z) and spaces.");
            return false;
        }
        return true;
    }

    // Checks if a student or instructor ID already exists in the list of users
    public static  boolean isDuplicateID(String id, Map<String, User> UsersMaps) {
        for (User user : UsersMaps.values()) {
            if (user instanceof Student student && student.getId().equals(id)) {
                System.out.println("A student with this ID already exists in the system. Please enter a different ID.");
                return true;
            } else if (user instanceof Instructor instructor && instructor.getId().equals(id)) {
                System.out.println("An instructor with this ID already exists in the system. Please enter a different ID.");
                return true;
            }
        }
        return false;
    }

    // Validates if the GPA is between 0.0 and 4.0
    public static boolean isValidGpa(String input) {
        if (!isValidString(input)) {
            return false;
        }
        try {
            double gpa = Double.parseDouble(input);
            if (gpa >= 0.0 && gpa <= 4.0) {
                return true;
            } else {
                System.out.println("Invalid input: GPA must be within the range of 0.0 to 4.0.");
                return false;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input: Please enter a valid numeric GPA .");
            return false;
        }
    } 

    // Validates if the student level is between 1 and 7
    public static boolean isValidStudentLevel(int level) {
        if (level >= 1 && level <= 7) {
            return true;
        }
        System.out.println("Invalid student level. The level must be between 1 and 7.");
        return false;
    }

    // Validates if the capacity is above a certain minimum value
    public static boolean isValidCapacity(int capacity) {
        int minCapacity = 1;
        if (capacity < minCapacity) {
            System.out.println("Invalid capacity. The minimum capacity must be greater than " + minCapacity + ".");
            return false;
        }
        return true;
    }

    // Validates if the given string is an assignment date in the future (YYYY-MM-DD format)
    public static boolean isValidDate(String dateStr) {
        try {
            LocalDate inputDate = LocalDate.parse(dateStr);
            if (inputDate.isBefore(LocalDate.now())) {
                System.out.println("The date should be in the future.");
                return false;
            }
            return true;
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format. Use YYYY-MM-DD.");
            return false;
        }
    }

    // Validates if the time slot is in the correct format (e.g., Mon 9-10)
    public static boolean isValidTimeSlot(String timeSlot) {
        if (timeSlot == null || timeSlot.trim().isEmpty()) {
            System.out.println("Invalid time slot: Cannot be null or empty.");
            return false;
        }

        // Regex for format: Mon 9-10, Tue 14-16, etc.
        String pattern = "^(Mon|Tue|Wed|Thu|Fri|Sat|Sun)\\s\\d{1,2}-\\d{1,2}$";

        if (!timeSlot.matches(pattern)) {
            System.out.println("Invalid time slot format. Use 'Day HH-HH' (e.g., Tue 10-12).");
            return false;
        }

        return true;
    }

    // Validates if the provided URL is correct
    public static boolean isValidURL(String link) {
        if (link == null || link.trim().isEmpty()) {
            System.out.println("Invalid URL: Cannot be null or empty.");
            return false;
        }

        // Modified regex: http(s):// is optional now
        String urlRegex = "^(https?://)?(([\\w\\d\\-]+\\.)+[a-zA-Z]{2,})";

        if (!link.matches(urlRegex)) {
            System.out.println("Invalid URL format.");
            return false;
        }

        return true;
    }

    // Validates course code format and uniqueness
    public static boolean isValidCourseCode(String code, ArrayList<Course> courses) {
        if (code == null || !code.matches("^[A-Z]{2,4}\\d{3}$")) {
            System.out.println("Error: Invalid course code format. Must be 2-4 letters followed by 3 digits (e.g., CS101, MATH201)");
            return false;
        }
        
        for (Course course : courses) {
            if (course.getCourseCode().equalsIgnoreCase(code)) {
                System.out.println("Error: A course with code " + code + " already exists.");
                return false;
            }
        }
        return true;
    }
}
