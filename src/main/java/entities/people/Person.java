package entities.people;

/**
 * The Person class is an abstract base class representing a generic person in the system.
 * It contains common attributes and behaviors shared among all people such as Students and Instructors.
 */
public abstract class Person extends User {

    // Unique identifier for the person (e.g., student ID or instructor ID)
    private String id;

    // Full name of the person
    private String name;

    // Constructor: Initializes a person with id, name, email, and password
    public Person(String id, String name, String email, String password) {
        super(email, password);
        this.id = id;
        this.name = name;
    }

    // ------------------ Getters ------------------

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    // ------------------ Setters ------------------

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    // ------------------ Abstract Behavior ------------------

    /**
     * Abstract method to be implemented by subclasses to display the profile details of the person.
     * This enforces that each subclass provides its own version of viewing a profile.
     */
    @Override
    public abstract void viewProfile();

    // ------------------ String Representation ------------------

    @Override
    public String toString() {
        return "name=" + name + "\n| id=" + id + "\n| email=" + getEmail();
    }
}
