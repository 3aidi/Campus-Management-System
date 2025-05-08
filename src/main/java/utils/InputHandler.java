package utils;

import entities.people.Instructor;
import entities.people.Student;
import java.util.Scanner;
import java.time.LocalDate;
import java.util.Map;

public class InputHandler {
    private static final Scanner scanner = new Scanner(System.in);

    // Method to get a valid string input from the user
    public static String getStringInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (InputValidator.isValidString(input)) {
                return input;
            }
        }
    }

    // Method to get a valid integer input from the user
    public static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input: Please enter a valid number.");
            }
        }
    }

    // Method to get a valid ID input (numbers only)
    public static String getIdInput(String prompt) {
        while (true) {
            String input = getStringInput(prompt);
            if (InputValidator.isNumbersOnly(input)) {
                return input;
            }
        }
    }

    // Method to get a valid student ID input, ensuring no duplicates
   public static String getStudentIdInput(String prompt, Map<String, Student> studentsMap) {
    while (true) {
        String id = getStringInput(prompt);
        // Check if id contains only numbers and if it's not a duplicate
        if (InputValidator.isNumbersOnly(id) && !InputValidator.isDuplicateID(id, studentsMap)) {
            return id;
        }
    }
}


    // Method to get a valid instructor ID input, ensuring no duplicates
    public static String getInstructorIdInput(String prompt, Map<String, Instructor> instructorsMap) {
        while (true) {
            String id = getStringInput(prompt);
            if (InputValidator.isNumbersOnly(id) && !(InputValidator.isDuplicateID(id, instructorsMap))) {
                return id;
            }
        }
    }

    // Method to get a valid GPA input
    public static String getGpaInput(String prompt) {
        while (true) {
            String input = getStringInput(prompt);
            if (InputValidator.isValidGpa(input)) {
                return input;
            }
        }
    }

    // Method to get a valid name input (letters only and spaces)
    public static String getNameInput(String prompt) {
        while (true) {
            String input = getStringInput(prompt);
            if (InputValidator.isLettersOnly(input)) {
                return input;
            }
        }
    }

    // Method to get a valid email input
   public static String getEmailInput(String prompt) {
    while (true) {
        String input = getStringInput(prompt);
        if (InputValidator.isValidEmail(input)) {
            return input;
        }
    }
}
    // Method to get a valid email input
   public static String getStudentEmailInput(String prompt, Map<String, Student> studentsMap) {
    while (true) {
        String input = getStringInput(prompt);
        if (InputValidator.isValidEmail(input, studentsMap)) {
            return input;
        }
    }
}
   
   public static String getInstructorsEmailInput(String prompt, Map<String, Instructor> instructorsMap) {
    while (true) {
        String input = getStringInput(prompt);
        if (InputValidator.isValidEmail(input, instructorsMap)) {
            return input;
        }
    }
}

    // Method to get a valid student level input
    public static int getStudentLevel(String prompt) {
        while (true) {
            int level = getIntInput(prompt);
            if (InputValidator.isValidStudentLevel(level)) {
                return level;
            }
        }
    }

    // Method to get a valid capacity input
    public static int getCapacity(String prompt) {
        while (true) {
            int capacity = getIntInput(prompt);
            if (InputValidator.isValidCapacity(capacity)) {
                return capacity;
            }
        }
    }

    // Method to get a valid date input (in YYYY-MM-DD format)
    public static LocalDate getDateInput(String prompt) {
        while (true) {
            String dateStr = getStringInput(prompt);
            if (InputValidator.isValidDate(dateStr)) {
                return LocalDate.parse(dateStr);
            }
        }
    }

    // Method to get a valid time slot input (day and time range)
    public static String getTimeSlot(String prompt) {
        while (true) {
            String timeSlot = getStringInput(prompt);
            if (InputValidator.isValidTimeSlot(timeSlot)) {
                return timeSlot;
            }
        }
    }

    // Method to get a valid URL input
    public static String getURLInput(String prompt) {
        while (true) {
            String input = getStringInput(prompt);
            if (InputValidator.isValidURL(input)) {
                return input;
            }
        }
    }
}
