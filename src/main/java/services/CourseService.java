package services;

import entities.Course;
import entities.Assignment;
import entities.AssignmentSubmission;
import entities.people.Student;
import entities.people.Instructor;
import java.time.LocalDate;
import java.util.ArrayList;

public final class CourseService {


    public static void enrolStudent(Course c, Student s) {
        if (c == null || s == null) { System.out.println("Invalid course or student."); return; }

        if (!c.getStudents().contains(s))          c.getStudents().add(s);
        if (!s.getEnrolledCourses().contains(c))   s.getEnrolledCourses().add(c);
    }

    
    
    public static void dropStudent(Course c, Student s) {
        if (c == null || s == null) { System.out.println("Invalid course or student."); return; }
        c.getStudents().remove(s);
        s.getEnrolledCourses().remove(c);
    }

    
    // print all enrolled students for specific  course
    public static void printRoster(Course c) {
        if (c == null) { System.out.println("Invalid course."); return; }

        System.out.println("Roster for " + c.getCourseCode() + ":");
        if (c.getStudents().isEmpty()) {
            System.out.println("  (no students)");
            return;
        }
        
        for (Student s : c.getStudents()) System.out.println(" • " + s.getName());
    }

    
    
    public static void assignInstructor(Course c, Instructor i) {
        if (c == null || i == null) { System.out.println("Invalid course or instructor."); return; }
        c.setInstructor(i);                                    // course → instructor
        if (!i.getTeachingCourses().contains(c))               // instructor → course
            i.getTeachingCourses().add(c);
    }

    
    
    public static void removeInstructor(Course c  ,  Instructor i) {
        if (c == null) return;
         c.setInstructor(null);       
        if (i != null) i.getTeachingCourses().remove(c);
       
    }


    // creat assignment for specific  course
    public static void createAssignmentForCourse(Course course, String title, String desc , LocalDate deadline) {
    if (course == null || title == null || desc == null ) {
        System.out.println("Cannot create assignment: Invalid input.");
        return;
    }
    Assignment a = new Assignment(title, desc, deadline);
     if (!course.getAssignments().contains(a))
     {
        course.getAssignments().add(a);
        System.out.println("Added \"" + title + "\" to " + course.getCourseCode());
     }
}

    
     // view all assignments that have been added
    public static void listAssignments(Course c) {
        if (c == null) { System.out.println("Invalid course."); return; }

        if (c.getAssignments().isEmpty()) {
            System.out.println("No assignments for " + c.getCourseCode());
            return;
        }
        for (Assignment a : c.getAssignments()) System.out.println(" • " + a);
    }
    
    
    // view all course that have been added
    public static void viewAvailableCourses( ArrayList<Course> availableCourses ) {
    if (availableCourses == null || availableCourses.isEmpty() ) {
        System.out.println("No courses");
        return;
    }
    
    System.out.println("Courses are :");
    for (Course course : availableCourses) {
            System.out.println(course.getCourseCode() + " - " + course.getCourseName() );
        }
    }
    
     
    // Submit the assignment for student
    public static void submitAssignment(Course course, Student student, Assignment assignment, String urlSubmission) {
      if (course == null || student == null || assignment == null || urlSubmission == null || urlSubmission.trim().isEmpty()) {
          System.out.println("Invalid input: course, student, assignment, or URL is null/empty.");
          return;
      }

      if (!course.getStudents().contains(student)) {
          System.out.println("Student is not enrolled in this course.");
          return;
      }

       AssignmentSubmission s = new AssignmentSubmission (assignment,  urlSubmission);
       student.submitAssignment(s);
      System.out.println("Assignment submitted successfully by " + student.getName() + " for course: " + course.getCourseCode());
    }
   
    
     //view All Assignments Submitions for a course 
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
                    System.out.println("  Assignment: " + submission.getAssignment().getTitle() + 
                                       " - Submission URL: " + submission.getUrl() + "- Submission date : " +  submission.getSubmissionTime()); 
                }
            }
        }
    }   
      
}
        
         
    
    



