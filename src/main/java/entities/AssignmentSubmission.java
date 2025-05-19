package entities;

import java.io.Serializable;
import java.time.LocalDateTime;


public class AssignmentSubmission implements Serializable {
    private final String urlSubmission;
    private final LocalDateTime submissionTime;  // Exact date and time of submission


    public AssignmentSubmission( String urlSubmission) {
        this.urlSubmission = urlSubmission;
        this.submissionTime = LocalDateTime.now();  // Capture current date and time
    }

    public String getUrl() {
        return urlSubmission;
    }

    public LocalDateTime getSubmissionTime() {
        return submissionTime;
    }
}
