package entities.campus;

/**
 * Represents a laboratory room on campus that can be reserved by time slot.
 * Inherits from Room and overrides reservation behavior.
 */
public class Lab extends Room {

    // Initializes the lab with capacity, room number, and building
    public Lab(int capacity, String roomNumber, String building) {
        super(capacity, roomNumber, building);
    }

    // Reserves the lab for a given time slot if it's available
    @Override
    public void reserve(String timeSlot) {
        if (isAvailable(timeSlot)) {
            getBookedSlots().add(timeSlot);
            System.out.println("Lab " + getRoomNumber() + " reserved for " + timeSlot);
        } else {
            System.out.println("Lab " + getRoomNumber() + " is already booked for " + timeSlot);
        }
    }

    // Checks if the lab is available for the given time slot
    @Override
    public boolean isAvailable(String timeSlot) {
        return !getBookedSlots().contains(timeSlot);
    }

    // Cancels a reservation for a specific time slot if it exists
    @Override
    public void unreserve(String timeSlot) {
        if (getBookedSlots().remove(timeSlot)) {
            System.out.println("Reservation for " + timeSlot + " in Lab " + getRoomNumber() + " canceled.");
        } else {
            System.out.println("No reservation found for " + timeSlot + " in Lab " + getRoomNumber() + ".");
        }
    }

    // Returns a string showing the lab’s details and booked slots
    @Override
    public String toString() {
        return "Lab: " + super.toString() +
               ", Booked Slots: " + (getBookedSlots().isEmpty() ? "None" : getBookedSlots());
    }
}
