package entities;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Represents a submission of an assignment by a student.
 */
public class AssignmentSubmission implements Serializable {
    private final Assignment assignment;
    private final String urlSubmission;
    private final LocalDateTime submissionTime;  // Exact date and time of submission


    public AssignmentSubmission(Assignment assignment, String urlSubmission) {
        this.assignment = assignment;
        this.urlSubmission = urlSubmission;
        this.submissionTime = LocalDateTime.now();  // Capture current date and time
    }

    public Assignment getAssignment() {
        return assignment;
    }

    public String getUrl() {
        return urlSubmission;
    }

    public LocalDateTime getSubmissionTime() {
        return submissionTime;
    }
}
