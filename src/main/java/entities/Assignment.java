package entities;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Represents an assignment with a title, description, and deadline.
 */
public class Assignment implements Serializable {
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

    // Checks if the assignment is overdue based on the current date
    public boolean isOverdue() {
        return LocalDate.now().isAfter(deadline);
    }

    // Returns a formatted string representation of the assignment
    @Override
    public String toString() {
        return "Title: " + title +
               "\nDescription: " + description +
               "\nDeadline: " + deadline +
               (isOverdue() ? " (Overdue)" : "");
    }
}
