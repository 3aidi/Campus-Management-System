package entities.campus;

/**
 * Represents a general resource on campus that has a limited capacity
 * and can be reserved for specific time slots.
 * This is an abstract class to be extended by specific resource types
 * like rooms, labs, etc.
 */
public abstract class CampusResource {

    // Maximum number of people that can use this resource at one time
    private int capacity;

    // Initializes the resource with a given capacity
    public CampusResource(int capacity) {
        this.capacity = capacity;
    }

    // Returns the capacity of this campus resource
    public int getCapacity() {
        return capacity;
    }

    // Abstract method: must be implemented to reserve this resource for a time slot
    public abstract void reserve(String timeSlot);

    // Abstract method: must be implemented to check availability for a time slot
    public abstract boolean isAvailable(String timeSlot);

    // Returns a string representation showing the capacity of the resource
    @Override
    public String toString() {
        return "Capacity: " + capacity;
    }
}
