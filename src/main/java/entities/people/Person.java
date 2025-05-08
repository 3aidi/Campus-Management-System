package entities.people;

/**
 * The Person class is an abstract base class representing a generic person in the system.
 * It contains common attributes and behaviors shared among all people such as Students and Instructors.
 */
public abstract class Person {

    // Unique identifier for the person (e.g., student ID or instructor ID)
    private final String id;

    // Full name of the person
    private final String name;

    // Email address of the person
    private String email;


    public Person(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

  
    public String getId() {
        return id;
    }


    public String getName() {
        return name;
    }


    public String getEmail() {
        return email;
    }


    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Abstract method to be implemented by subclasses to display the profile details of the person.
     * This enforces that each subclass provides its own version of viewing a profile.
     */
    public abstract void viewProfile();


    @Override
    public String toString() {
        return "name=" + name + "\n| id=" + id + "\n| email=" + email;
    }
}
