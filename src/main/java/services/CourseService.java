package services;

import entities.Course;
import entities.Assignment;
import entities.AssignmentSubmission;
import entities.people.Student;
import entities.people.Instructor;
import java.time.LocalDate;
import java.util.ArrayList;

public final class CourseService {
    
    private static final String BORDER = "=".repeat(80);
    private static final String BORDER_2 = "=".repeat(30); 
    
    private CourseService (){}

    // Enroll a student in a course
    public static void enrolStudent(Course c, Student s) {

        if (!c.getStudents().contains(s) && !s.getEnrolledCourses().contains(c)) {
            c.getStudents().add(s);
            s.getEnrolledCourses().add(c);
            System.out.println(s.getName() + " has been successfully enrolled in " + c.getCourseName());
        }
        else {
            System.out.println("Error: Student is already enrolled in this course.");
        }
    }

    // Remove a student from a course
    public static void dropStudent(Course c, Student s) {
        if (c.getStudents().contains(s) && s.getEnrolledCourses().contains(c)) {
            c.getStudents().remove(s);
            s.getEnrolledCourses().remove(c);
            System.out.println(s.getName() + " has been successfully dropped from " + c.getCourseName());
        }
        else {
            System.out.println("Error: Student is not enrolled in this course.");
        }
    }

    // Print all enrolled students for a specific course
    public static void printRoster(Course c) {
        System.out.println(BORDER);
        System.out.println("COURSE ROSTER: " + c.getCourseName());
        System.out.println(BORDER);

        if (c.getStudents().isEmpty()) {
            System.out.println("No students currently enrolled.");
            return;
        }

        System.out.printf("%-10s | %-20s | %-15s%n", "ID", "Name", "Email");
        System.out.println(BORDER);

        for (Student s : c.getStudents()) {
            System.out.printf("%-10s | %-20s | %-15s%n",
                s.getId(),
                s.getName(),
                s.getEmail());
        }
        System.out.println(BORDER);
    }

    // Assign an instructor to a course
    public static void assignInstructor(Course c, Instructor i) {
        if (!i.getTeachingCourses().contains(c)) {
            c.setInstructor(i);
            i.getTeachingCourses().add(c);
            System.out.println(i.getName() + " has been successfully assigned to " + c.getCourseName());
        }
        else {
            System.out.println("Error: Instructor is already teaching this course.");
        }
    }

    // Remove an instructor from a course
    public static void removeInstructor(Course c) {
        if (c.getInstructor().getTeachingCourses().contains(c)) {
            c.setInstructor(null);
            c.getInstructor().getTeachingCourses().remove(c);
            System.out.println(c.getInstructor().getName() + " has been successfully removed from " + c.getCourseName());
        }
        else {
            System.out.println("Error: Instructor is not teaching this course.");
        }
    }

    // Create a new assignment for a course
    public static void createAssignmentForCourse(Course course, String title, String desc, LocalDate deadline) {
        if (title == null || title.trim().isEmpty() || desc == null || desc.trim().isEmpty()) {
            System.out.println("\nError: Cannot create assignment - Title or description is empty.");
            return;
        }

        // Check for duplicate title
        for (Assignment a : course.getAssignments()) {
            if (a.getTitle().equalsIgnoreCase(title)) {
                System.out.println("\nError: Assignment with title \"" + title + "\" already exists in " + course.getCourseCode());
                return; 
            }
        }

        Assignment newAssignment = new Assignment(title, desc, deadline);
        course.getAssignments().add(newAssignment);

        System.out.println("\nSuccess: Added assignment \"" + title + "\" to " + course.getCourseCode());
    }

    // view all assignments submessions for a course
    public static void listAssignments(Course c) {
        System.out.println(BORDER);
        System.out.println("ASSIGNMENTS FOR: " + c.getCourseName());
        System.out.println(BORDER);

        if (c.getAssignments().isEmpty()) {
            System.out.println("No assignments available.");
            return;
        }

        System.out.printf("%-30s | %-12s | %-8s%n", "Title", "Deadline", "Status");
        System.out.println(BORDER);

        for (Assignment a : c.getAssignments()) {
            System.out.printf("%-30s | %-12s | %-8s%n",
                a.getTitle(),
                a.getDeadline(),
                a.isOverdue() ? "Overdue" : "Active");
        }
        System.out.println(BORDER);
    }

    // View all available courses
    public static void viewAvailableCourses(ArrayList<Course> availableCourses) {
        System.out.println(BORDER);
        System.out.println("AVAILABLE COURSES");
        System.out.println(BORDER);

        if (availableCourses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }

        System.out.printf("%-15s | %-30s | %-15s%n", "Course Code", "Course Name", "Instructor");
        System.out.println(BORDER);

        for (Course course : availableCourses) {
            String instructorName = course.getInstructor() != null ? course.getInstructor().getName() : "Not Assigned";
            System.out.printf("%-15s | %-30s | %-15s%n",
                course.getCourseCode(),
                course.getCourseName(),
                instructorName);
        }
        System.out.println(BORDER);
    }

    // Submit an assignment by a student
    public static void submitAssignment(Course course, Student student, Assignment assignment, String urlSubmission) {
        if (student.getSubmittedAssignments().containsKey(assignment)) {
            System.out.println("\nError: You have already submitted this assignment.");
            return;
        }

        AssignmentSubmission submission = new AssignmentSubmission(urlSubmission);
        student.getSubmittedAssignments().put(assignment, submission);
        System.out.println("\nSuccess: Assignment submitted successfully");
    }

    // View all assignment submissions for a course
    public static void viewAllAssignmentsSubmittedByStudents(Course course) {
        System.out.println(BORDER_2);
        System.out.println("ASSIGNMENT SUBMISSIONS: " + course.getCourseName());
        System.out.println(BORDER_2);

        // Check if course has no students
        if (course.getStudents().isEmpty()) {
            System.out.println("No students enrolled in this course.");
            return;
        }

        // Check if course has no assignments
        if (course.getAssignments().isEmpty()) {
            System.out.println("No assignments available for this course.");
            return;
        }

        for (Student student : course.getStudents()) {
            System.out.println("\nStudent: " + student.getName() + " (" + student.getId() + ")");
            System.out.println(BORDER);

            System.out.printf("%-30s | %-65s | %-20s%n",
                "Assignment", "Submission URL", "Submission Date");
            System.out.println(BORDER);

            // Show all assignments for this course
            for (Assignment assignment : course.getAssignments()) {
                AssignmentSubmission submission = student.getSubmissionForAssignment(assignment);
                if (submission != null) {
                    System.out.printf("%-30s | %-40s | %-20s%n",
                        assignment.getTitle(),
                        submission.getUrl(),
                        submission.getSubmissionTime());
                } else {
                    System.out.printf("%-30s | %-40s | %-20s%n",
                        assignment.getTitle(),
                        "Not Submitted",
                        "N/A");
                }
            }
            System.out.println(BORDER);
        }
    }
}
