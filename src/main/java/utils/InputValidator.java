package utils;

import entities.people.Instructor;
import entities.people.Student;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Map;

public class InputValidator {

    // Checks if a string is valid (not null or empty)
    public static boolean isValidString(String input) {
        if (input == null || input.trim().isEmpty()) {
            System.out.println("Invalid input: Value cannot be null or empty.");
            return false;
        }
        return true;
    }

    // Checks if a string contains only numbers (0-9)
    public static boolean isNumbersOnly(String input) {
        if (!isValidString(input)) {
            return false;
        }
        if (!input.matches("\\d+")) {
            System.out.println("Invalid input: Must contain only numbers (0-9).");
            return false;
        }
        return true;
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
                System.out.println("Invalid input: GPA must be between 0.0 and 4.0.");
                return false;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input: GPA must be a number.");
            return false;
        }
    }

    // Checks if a string contains only letters and spaces
    public static boolean isLettersOnly(String input) {
        if (!isValidString(input)) {
            return false;
        }
        if (!input.matches("[a-zA-Z\\s]+")) {
            System.out.println("Invalid input: Must contain only letters (a-z, A-Z) and spaces.");
            return false;
        }
        return true;
    }

    // Validates if the email has a correct format
    public static <T> boolean isValidEmail(String email, Map<String, T> usersMap) {
    
    String emailRegex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
    if (!email.matches(emailRegex)) {
        System.out.println("Invalid email format. Example: user@example.com");
        return false;
    }

    if (usersMap.containsKey(email)) {
        System.out.println("This email is already registered. Please use a different email.");
        return false;
    }

    return true;
}
    // Validates if the email has a correct format
    public static boolean isValidEmail(String email) {
    
    String emailRegex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
    if (!email.matches(emailRegex)) {
        System.out.println("Invalid email format. Example: user@example.com");
        return false;
    }

    return true;
}


    // Validates if the student level is between 1 and 7
    public static boolean isValidStudentLevel(int level) {
        if (level >= 1 && level <= 7) {
            return true;
        }
        System.out.println("Invalid student level. Must be between 1 and 7.");
        return false;
    }

    // Validates if the capacity is above a certain minimum value
    public static boolean isValidCapacity(int capacity) {
        int minCapacity = 1;
        if (capacity < minCapacity) {
            System.out.println("Invalid capacity. Must be more than " + minCapacity + ".");
            return false;
        }
        return true;
    }

        // Validates if the given string is a valid date (YYYY-MM-DD format) and in future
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
            String urlRegex = "^(https?://)?"                        // optional http/https
                            + "(([\\w\\d\\-]+\\.)+[a-zA-Z]{2,})"  ;   // domain like example.com

            if (!link.matches(urlRegex)) {
                System.out.println("Invalid URL format. ");
                return false;
            }

            return true;
        }


    // Checks if a student or instructor ID already exists in the list of students
  public static <T> boolean isDuplicateID(String id, Map<String, T> usersMap) {
    for (T user : usersMap.values()) {
        if (user instanceof Student student && student.getId().equals(id)) {
            System.out.println("A student with this ID already exists. Please enter a different ID.");
            return true;
        } else if (user instanceof Instructor instructor && instructor.getId().equals(id)) {
            System.out.println("An instructor with this ID already exists. Please enter a different ID.");
            return true;
        }
    }
    return false;
}

}
