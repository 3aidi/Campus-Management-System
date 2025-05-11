package utils;

import entities.people.User;
import java.util.Scanner;
import java.time.LocalDate;
import java.util.Map;

public abstract class InputHandler {
    private static final Scanner scanner = new Scanner(System.in);

    public static String getStringInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (InputValidator.isValidString(input)) {
                return input;
            }
        }
    }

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

    public static String getIdInput(String prompt) {
        while (true) {
            String input = getStringInput(prompt);
            if (InputValidator.isNumbersOnly(input)) {
                return input;
            }
        }
    }

    public static  String getUniqueIdInput(String prompt, Map<String, User> UsersMaps) {
        while (true) {
            String id = getIdInput(prompt);
            if (!InputValidator.isDuplicateID(id, UsersMaps)) {
                return id;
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

    public static String getNameInput(String prompt) {
        while (true) {
            String input = getStringInput(prompt);
            if (InputValidator.isLettersOnly(input)) {
                return input;
            }
        }
    }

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
            int level = getIntInput(prompt);
            if (InputValidator.isValidStudentLevel(level)) {
                return level;
            }
        }
    }

    public static int getCapacity(String prompt) {
        while (true) {
            int capacity = getIntInput(prompt);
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
}
