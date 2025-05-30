Project Name: Virtual Smart Campus Management System (VSCMS)
Course: CSE015 – Object-Oriented Programming

Developer: Mahmoud saad elaidi [224101559]
           Khaled moayad       [224101672]
           Rawan hosny said    [224101653]
           Sandy Ehab Kamal    [224101659]

===================================================================

Introduction
-----------
The Virtual Smart Campus Management System (VSCMS) is a comprehensive Java-based application designed to manage various aspects of an educational institution. It provides functionality for managing courses, assignments, students, instructors, and campus resources. The system implements a role-based access control system with separate interfaces for administrators, instructors, and students.

Main Classes and Their Responsibilities
-------------------------------------

1. Person (Abstract Class)
   - Base class for all people in the system
   - Contains common attributes: id, name, email, password
   - Defines abstract method viewProfile()

2. Student (Extends Person)
   - Manages student-specific data and operations
   - Handles course enrollment, assignment submissions
   - Tracks GPA and academic level
   - Implements Notifiable interface for receiving notifications

3. Instructor (Extends Person)
   - Manages instructor-specific data and operations
   - Handles course teaching assignments
   - Creates and grades assignments
   - Implements Notifiable interface for receiving notifications

4. Course
   - Manages course information and relationships
   - Tracks enrolled students and assigned instructor
   - Maintains list of course assignments
   - Handles course code and name

5. Assignment
   - Manages assignment details
   - Tracks submission deadlines
   - Handles assignment submissions from students

6. CourseService
   - Provides business logic for course-related operations
   - Handles student enrollment/dropping
   - Manages instructor assignments
   - Processes assignment submissions

7. Menu Classes (AdminMenu, InstructorMenu, StudentMenu)
   - Implements user interfaces for different roles
   - Handles user input and navigation
   - Provides role-specific functionality

Object-Oriented Programming Principles
-----------------------------------

1. Encapsulation
   - Private fields in all classes (e.g., Course's courseCode, courseName)
   - Public getters and setters for controlled access
   - Data hiding through private modifiers
   - Example: Student's GPA and level are private with validation in setters

2. Inheritance
   - Person class serves as the base class
   - Student and Instructor inherit from Person
   - Common attributes and behaviors are defined in the parent class
   - Child classes extend functionality with role-specific features

3. Abstraction
   - Person class is abstract with abstract viewProfile() method
   - Notifiable interface defines contract for notification handling
   - Abstract methods ensure consistent implementation across subclasses

4. Polymorphism
   - viewProfile() method is overridden in Student and Instructor
   - Different implementations for different roles
   - Dynamic method dispatch based on object type
   - Interface-based polymorphism through Notifiable

Program Structure
---------------
The program follows a modular design with clear separation of concerns:

1. Entity Layer
   - Core business objects (Person, Course, Assignment)
   - Data models and relationships

2. Service Layer
   - Business logic implementation
   - CourseService handles course-related operations
   - NotificationService manages messaging

3. UI Layer
   - Menu-based user interfaces
   - Role-specific menus (Admin, Instructor, Student)
   - Input handling and validation

4. Utility Layer
   - InputHandler for user input processing
   - Common utility functions
   - Constants and shared resources

The system uses a menu-driven interface with clear navigation paths for each user role, making it intuitive and easy to use while maintaining a robust and maintainable codebase. 