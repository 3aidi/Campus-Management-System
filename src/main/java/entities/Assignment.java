package entities;

import java.time.LocalDate;

/**
 * Represents an assignment with a title, description, and deadline.
 */
public class Assignment {
    private final String title;
    private final String description;
    private final LocalDate deadline;

    // Constructor: Initializes the assignment with the title, description, and deadline
    public Assignment(String title, String description, LocalDate deadline) {
        this.title = title;
        this.description = description;
        this.deadline = deadline;
    }

    // Getter: Returns the title of the assignment
    public String getTitle() {
        return title;
    }

    // Getter: Returns the description of the assignment
    public String getDescription() {
        return description;
    }

    // Getter: Returns the deadline of the assignment
    public LocalDate getDeadline() {
        return deadline;
    }

    // Returns a string representation of the assignment including title, description, and deadline
    @Override
    public String toString() {
        return title + " – " + description + " (Deadline: " + deadline + ")";
    }
}
