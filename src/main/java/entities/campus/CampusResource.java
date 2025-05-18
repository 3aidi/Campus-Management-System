package entities.campus;

import java.io.Serializable;

public abstract class CampusResource implements Serializable {

    // Maximum number of people that can use this resource at one time
    private final int capacity;

    // Initializes the resource with a given capacity
    public CampusResource(int capacity) {
        this.capacity = capacity;
    }

    // Returns the capacity of this campus resource
    public int getCapacity() {
        return capacity;
    }

    // Returns a string representation showing the capacity of the resource
    @Override
    public String toString() {
        return "Capacity: " + capacity;
    }
}
