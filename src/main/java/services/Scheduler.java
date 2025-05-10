package services;

import entities.campus.Room;

public class Scheduler {

    // Checks if the room is available for the given time slot
    private static boolean isAvailable(Room room, String timeSlot) {
        return !room.getBookedSlots().contains(timeSlot);
    }

    // Schedules a room for the given time slot
    public static void scheduleRoom(Room room, String timeSlot) {
        if (isAvailable(room, timeSlot)) {
            room.getBookedSlots().add(timeSlot);
            System.out.println("Room " + room.getRoomNumber() + " reserved for " + timeSlot);
        } else {
            System.out.println("Room " + room.getRoomNumber() + " is already booked for " + timeSlot);
        }
    }

    // Unreserves a room for the given time slot
    public static void unreserveRoom(Room room, String timeSlot) {
        if (room.getBookedSlots().remove(timeSlot)) {
            System.out.println("Reservation for " + timeSlot + " in Room " + room.getRoomNumber() + " canceled.");
        } else {
            System.out.println("No reservation found for " + timeSlot + " in Room " + room.getRoomNumber() + ".");
        }
    }

    // Displays the room's schedule
    public static void viewSchedule(Room room) {
        System.out.println("Booked slots for Room " + room.getRoomNumber() + ":");
        if (room.getBookedSlots().isEmpty()) {
            System.out.println("No booked slots.");
        } else {
            for (String slot : room.getBookedSlots()) {
                System.out.println(" • " + slot);
            }
        }
    }
}
