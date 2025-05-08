package services;

import entities.campus.Room;

public class Scheduler {
    public static void scheduleRoom(Room room, String timeSlot) {
        if (room == null || timeSlot == null || timeSlot.isEmpty()) {
            System.out.println("Invalid room or time slot.");
            return;
        }
        room.reserve(timeSlot);
    }

    public static void unreserveRoom(Room room, String timeSlot) {
        if (room == null || timeSlot == null || timeSlot.isEmpty()) {
            System.out.println("Invalid room or time slot.");
            return;
        }
        room.unreserve(timeSlot);
    }

    public static void viewSchedule(Room room) {
        if (room == null) {
            System.out.println("Invalid room.");
            return;
        }
        room.showBookedSlots();
    }
}