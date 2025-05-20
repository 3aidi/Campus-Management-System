package utils;

import entities.people.User;
import java.util.Scanner;
import java.time.LocalDate;
import java.util.Map;
import java.util.ArrayList;
import entities.Course;

public final class InputHandler {
    
    private static final Scanner scanner = new Scanner(System.in);

    private InputHandler() {}

    public static String getStringInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (InputValidator.isValidString(input)) {
                return input;
            }
        }
    }

    public static String getIntInputAsString(String prompt) {
        while (true) {
            String input = getStringInput(prompt);
            if (InputValidator.isNumeric(input)) {
                return input;
            }
        }
    }

    public static int getIntInputAsInt(String prompt) {
        while (true) {
            String input = getStringInput(prompt);
            if (InputValidator.isNumeric(input)) {
                return Integer.parseInt(input);
            }
        }
    }

    public static String getNameInput(String prompt) {
        while (true) {
            String input = getStringInput(prompt);
            if (InputValidator.isLettersOnly(input)) {
                return input;
            }
        }
    }

    public static  String getUniqueIdInput(String prompt, Map<String, User> UsersMaps) {
        while (true) {
            String id = getIntInputAsString(prompt);
            if (!InputValidator.isDuplicateID(id, UsersMaps)) {
                return id;
            }
        }
    }

    // we keep this for login proccess 
    public static String getEmailInput(String prompt) {
        while (true) {
            String input = getStringInput(prompt);
            if (InputValidator.isValidEmail(input)) {
                return input;
            }
        }
    }

    public static  String getUniqueEmailInput(String prompt , Map<String, User> UsersMaps  ) {
        while (true) {        
            String input = getEmailInput(prompt);
            if (InputValidator.isUniqueEmail(input, UsersMaps)) {
                return input;
            }
        }
    }

    public static int getStudentLevel(String prompt) {
        while (true) {
            int level = getIntInputAsInt(prompt);
            if (InputValidator.isValidStudentLevel(level)) {
                return level;
            }
        }
    }

    
    public static String getGpaInput(String prompt) {
        while (true) {
            String input = getStringInput(prompt);
            if (InputValidator.isValidGpa(input)) {
                return input;
            }
        }
    }


    public static int getCapacity(String prompt) {
        while (true) {
            int capacity = getIntInputAsInt(prompt) ;
            if (InputValidator.isValidCapacity(capacity)) {
                return capacity;
            }
        }
    }

    public static LocalDate getDateInput(String prompt) {
        while (true) {
            String dateStr = getStringInput(prompt);
            if (InputValidator.isValidDate(dateStr)) {
                return LocalDate.parse(dateStr);
            }
        }
    }

    public static String getTimeSlot(String prompt) {
        while (true) {
            String timeSlot = getStringInput(prompt);
            if (InputValidator.isValidTimeSlot(timeSlot)) {
                return timeSlot;
            }
        }
    }

    public static String getURLInput(String prompt) {
        while (true) {
            String input = getStringInput(prompt);
            if (InputValidator.isValidURL(input)) {
                return input;
            }
        }
    }

    public static String getUniqueCourseCodeInput(String prompt, ArrayList<Course> courses) {
        while (true) {
            String input = getStringInput(prompt);
            if (InputValidator.isValidCourseCode(input, courses)) {
                return input;
            }
        }
    }
}
