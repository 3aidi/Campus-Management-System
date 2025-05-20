package services;

import entities.campus.Room;

public final class Scheduler {

    private Scheduler() {}

    private static final String BORDER = "=".repeat(50);

    // Checks if the room is available for the given time slot
    private static boolean isAvailable(Room room, String timeSlot) {
        return !room.getBookedSlots().contains(timeSlot);
    }

    // Schedules a room for the given time slot
    public static void scheduleRoom(Room room, String timeSlot) {
        if (isAvailable(room, timeSlot)) {
            room.getBookedSlots().add(timeSlot);
            System.out.println(BORDER);
            System.out.println("ROOM RESERVATION SUCCESSFUL");
            System.out.println(BORDER);
            System.out.printf("Room: %s%n", room.getRoomNumber());
            System.out.printf("Building: %s%n", room.getBuilding());
            System.out.printf("Time Slot: %s%n", timeSlot);
            System.out.printf("Capacity: %d%n", room.getCapacity());
            System.out.println(BORDER);
        } else {
            System.out.println(BORDER);
            System.out.println("RESERVATION FAILED");
            System.out.println(BORDER);
            System.out.println("Error: Room " + room.getRoomNumber() + " is already reserved for " + timeSlot);
            System.out.println(BORDER);
        }
    }

    // Unreserves a room for the given time slot
    public static void unreserveRoom(Room room, String timeSlot) {
        if (room.getBookedSlots().remove(timeSlot)) {
            System.out.println(BORDER);
            System.out.println("RESERVATION CANCELLED");
            System.out.println(BORDER);
            System.out.printf("Room: %s%n", room.getRoomNumber());
            System.out.printf("Building: %s%n", room.getBuilding());
            System.out.printf("Cancelled Time Slot: %s%n", timeSlot);
            System.out.println(BORDER);
        } else {
            System.out.println(BORDER);
            System.out.println("CANCELLATION FAILED");
            System.out.println(BORDER);
            System.out.println("Error: No reservation exists for " + timeSlot + " in Room " + room.getRoomNumber());
            System.out.println(BORDER);
        }
    }

    // Displays the room's schedule
    public static void viewSchedule(Room room) {
        System.out.println(BORDER);
        System.out.println("ROOM SCHEDULE");
        System.out.println(BORDER);
        System.out.printf("Room: %s%n", room.getRoomNumber());
        System.out.printf("Building: %s%n", room.getBuilding());
        System.out.printf("Capacity: %d%n", room.getCapacity());
        System.out.println(BORDER);

        if (room.getBookedSlots().isEmpty()) {
            System.out.println("No reservations are currently booked.");
        } else {
            System.out.printf("%-15s | %-30s%n", "Day", "Time Slot");
            System.out.println(BORDER);
            
            for (String slot : room.getBookedSlots()) {
                String[] parts = slot.split(" ");
                System.out.printf("%-15s | %-30s%n", parts[0], parts[1]); 
            }
        }
        System.out.println(BORDER);
    }
}
