package entities;

import entities.people.Student;
import entities.people.Instructor;
import java.util.ArrayList;
import java.io.Serializable;

/**
 * Represents a course offered in the system. It contains course details,
 * assignments, students, and instructor.
 */
public class Course implements Serializable {

    private String courseCode;
    private String courseName;
    private Instructor instructor;
    private ArrayList<Student> students;
    private ArrayList<Assignment> assignments;

    // Constructor: Initializes a new course with its course code and name
    public Course(String courseCode, String courseName) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.students = new ArrayList<>();
        this.assignments = new ArrayList<>();
    }

    // Getter: Returns the course code of the course
    public String getCourseCode() {
        return courseCode;
    }

    // Setter: Sets the course code for the course
    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    // Getter: Returns the course name of the course
    public String getCourseName() {
        return courseName;
    }

    // Setter: Sets the course name for the course
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    // Getter: Returns the instructor of the course
    public Instructor getInstructor() {
        return instructor;
    }

    // Setter: Sets the instructor for the course
    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }

    // Getter: Returns the list of students enrolled in the course
    public ArrayList<Student> getStudents() {
        return students;
    }

    // Setter: Sets the list of students enrolled in the course
    public void setStudents(ArrayList<Student> students) {
        this.students = students;
    }

    // Getter: Returns the list of assignments for the course
    public ArrayList<Assignment> getAssignments() {
        return assignments;
    }

    // Setter: Sets the list of assignments for the course
    public void setAssignments(ArrayList<Assignment> assignments) {
        this.assignments = assignments;
    }

    // Returns a string representation of the course with its details
    @Override
    public String toString() {
        String border = "=".repeat(100);
        System.out.println(border);
        System.out.printf("%-10s | %-20s | %-25s | %-15s%n",
            "Code", "Name", "Instructor", "Students");
        System.out.println(border);
        System.out.printf("%-10s | %-20s | %-25s | %-10d%n",
            courseCode,
            courseName,
            instructor != null ? instructor.getName() : "Unassigned",
            students.size());
        System.out.println(border);
        return courseCode + " - " + courseName;
    }
}
