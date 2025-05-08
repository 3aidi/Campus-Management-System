package entities.campus;

/**
 * Represents a library room that can be reserved on campus.
 * Inherits behavior from the Room class and customizes reservation logic.
 */
public class Library extends Room {

    // Initializes the library with its capacity, room number, and building
    public Library(int capacity, String roomNumber, String building) {
        super(capacity, roomNumber, building);
    }

    // Attempts to reserve the library for a specific time slot
    @Override
    public void reserve(String timeSlot) {
        if (isAvailable(timeSlot)) {
            getBookedSlots().add(timeSlot);
            System.out.println("Library " + getRoomNumber() + " reserved for " + timeSlot);
        } else {
            System.out.println("Library " + getRoomNumber() + " is already booked for " + timeSlot);
        }
    }

    // Checks whether the library is available at the given time slot
    @Override
    public boolean isAvailable(String timeSlot) {
        return !getBookedSlots().contains(timeSlot);
    }

    // Cancels an existing reservation for the specified time slot, if found
    @Override
    public void unreserve(String timeSlot) {
        if (getBookedSlots().remove(timeSlot)) {
            System.out.println("Reservation for " + timeSlot + " in Library " + getRoomNumber() + " canceled.");
        } else {
            System.out.println("No reservation found for " + timeSlot + " in Library " + getRoomNumber() + ".");
        }
    }

    // Returns a string that describes the library and its current reservations
    @Override
    public String toString() {
        return "Library: " + super.toString() +
               ", Booked Slots: " + (getBookedSlots().isEmpty() ? "None" : getBookedSlots());
    }
}
