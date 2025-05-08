package entities.campus;

import java.util.ArrayList;

/**
 * Represents a room on campus that can be reserved for various time slots.
 * Inherits from CampusResource, providing the foundation for booking and availability checks.
 */
public class Room extends CampusResource {

    private String roomNumber;
    private String building;
    private final ArrayList<String> bookedSlots = new ArrayList<>();

    // Initializes the room with capacity, room number, and building
    public Room(int capacity, String roomNumber, String building) {
        super(capacity);
        this.roomNumber = roomNumber;
        this.building = building;
    }

    // Checks whether the room is available for the given time slot
    @Override
    public boolean isAvailable(String timeSlot) {
        return !bookedSlots.contains(timeSlot);
    }

    // Reserves the room for the specified time slot if it's available
    @Override
    public void reserve(String timeSlot) {
        if (isAvailable(timeSlot)) {
            bookedSlots.add(timeSlot);
            System.out.println("Room " + roomNumber + " reserved for " + timeSlot);
        } else {
            System.out.println("Room " + roomNumber + " is already booked for " + timeSlot);
        }
    }

    // Cancels a reservation for a given time slot, if it exists
    public void unreserve(String timeSlot) {
        if (bookedSlots.remove(timeSlot)) {
            System.out.println("Reservation for " + timeSlot + " in Room " + roomNumber + " canceled.");
        } else {
            System.out.println("No reservation found for " + timeSlot + " in Room " + roomNumber + ".");
        }
    }

    // Displays all booked time slots for the room
    public void showBookedSlots() {
        System.out.println("Booked slots for Room " + roomNumber + ":");
        if (bookedSlots.isEmpty()) {
            System.out.println("  (none)");
        } else {
            for (String slot : bookedSlots) {
                System.out.println(" • " + slot);
            }
        }
    }

    // Getters and setters for room number and building
    public ArrayList<String> getBookedSlots() {
        return bookedSlots;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getBuilding() {
        return building;
    }

    public void setBuilding(String building) {
        this.building = building;
    }

    // Returns a string that describes the room and its basic details
    @Override
    public String toString() {
        return "Room " + roomNumber + " - Building: " + building +
               ", Capacity: " + getCapacity();
    }
}
