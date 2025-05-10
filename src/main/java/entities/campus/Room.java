package entities.campus;

import java.util.ArrayList;

/**
 * Represents a room on campus, such as a classroom or lab.
 * Each room has a capacity, a room number, a building name, and a list of booked time slots.
 */
public class Room extends CampusResource {

    // ------------------ Fields ------------------

    private String roomNumber;
    private String building;
    private final ArrayList<String> bookedSlots = new ArrayList<>();

    // ------------------ Constructor ------------------

    /**
     * Initializes the room with capacity, room number, and building.
     */
    public Room(int capacity, String roomNumber, String building) {
        super(capacity);
        this.roomNumber = roomNumber;
        this.building = building;
    }

    // ------------------ Getters and Setters ------------------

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

    // ------------------ String Representation ------------------

    @Override
    public String toString() {
        return "Room " + roomNumber + " - Building: " + building +
               ", Capacity: " + getCapacity();
    }
}
