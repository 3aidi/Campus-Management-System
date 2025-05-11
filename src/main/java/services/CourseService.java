package services;

import entities.Course;
import entities.Assignment;
import entities.AssignmentSubmission;
import entities.people.Student;
import entities.people.Instructor;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public final class CourseService {

    // Enroll a student in a course
    public static void enrolStudent(Course c, Student s) {
        if (!c.getStudents().contains(s)) 
            c.getStudents().add(s);

        if (!s.getEnrolledCourses().contains(c)) 
            s.getEnrolledCourses().add(c);
    }

    // Remove a student from a course
    public static void dropStudent(Course c, Student s) {
        c.getStudents().remove(s);
        s.getEnrolledCourses().remove(c);
    }

    // Print all enrolled students for a specific course
    public static void printRoster(Course c) {
        System.out.println("Roster for " + c.getCourseCode() + ":");

        if (c.getStudents().isEmpty()) {
            System.out.println("  (no students)");
            return;
        }

        for (Student s : c.getStudents()) {
            System.out.println(" • " + s.getName());
        }
    }

    // Assign an instructor to a course
    public static void assignInstructor(Course c, Instructor i) {
        if (!i.getTeachingCourses().contains(c)) {
            c.setInstructor(i);
            i.getTeachingCourses().add(c);
        }
    }

    // Remove an instructor from a course
    public static void removeInstructor(Course c) {
        if (c.getInstructor().getTeachingCourses().contains(c)) {
            c.setInstructor(null);
            c.getInstructor().getTeachingCourses().remove(c);
        }
    }

    // Create a new assignment for a course
    public static void createAssignmentForCourse(Course course, String title, String desc, LocalDate deadline) {
        if (title == null || title.trim().isEmpty() || desc == null || desc.trim().isEmpty()) {
            System.out.println("Cannot create assignment: Title or description is empty.");
            return;
        }

        // Check for duplicate title
        for (Assignment a : course.getAssignments()) {
            if (a.getTitle().equalsIgnoreCase(title)) {
                System.out.println("Assignment with title \"" + title + "\" already exists in " + course.getCourseCode());
                return;
            }
        }

        Assignment newAssignment = new Assignment(title, desc, deadline);
        course.getAssignments().add(newAssignment);

        System.out.println("Added \"" + title + "\" to " + course.getCourseCode());
    }

    // List all assignments for a course
    public static void listAssignments(Course c) {
        if (c.getAssignments().isEmpty()) {
            System.out.println("No assignments for " + c.getCourseCode());
            return;
        }

        for (Assignment a : c.getAssignments()) {
            System.out.println(" • " + a);
        }
    }

    // View all available courses
    public static void viewAvailableCourses( List<Course> availableCourses) {
        if (availableCourses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }

        System.out.println("Available Courses:");
        for (Course course : availableCourses) {
            System.out.println(course.getCourseCode() + " - " + course.getCourseName());
        }
    }

    // Submit an assignment by a student
    public static void submitAssignment(Course course, Student student, Assignment assignment, String urlSubmission) {
        if (!course.getStudents().contains(student)) {
            System.out.println("Student is not enrolled in this course.");
            return;
        }

        AssignmentSubmission s = new AssignmentSubmission(assignment, urlSubmission);
        student.getSubmittedAssignments().add(s);

        System.out.println("Assignment submitted successfully by " + student.getName()
                + " for course: " + course.getCourseCode());
    }

    // View all assignment submissions for a course
    public static void viewAllAssignmentsSubmittedByStudents(Course course) {
        if (course == null) {
            System.out.println("Course is null.");
            return;
        }

        if (course.getStudents().isEmpty()) {
            System.out.println("No students enrolled in the course.");
            return;
        }

        System.out.println("Assignments submitted by students in " + course.getCourseCode() + ":");

        for (Student student : course.getStudents()) {
            System.out.println("\nStudent: " + student.getName());

            if (student.getSubmittedAssignments().isEmpty()) {
                System.out.println("  No assignments submitted.");
            } else {
                for (AssignmentSubmission submission : student.getSubmittedAssignments()) {
                    System.out.println("  Assignment: " + submission.getAssignment().getTitle()
                            + " - Submission URL: " + submission.getUrl()
                            + " - Submission Date: " + submission.getSubmissionTime());
                }
            }
        }
    }
}
