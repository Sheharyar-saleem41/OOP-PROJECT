/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cyberfaculty;

public class TimeTableManager {

    // Objects passed as parameters
    public boolean addTimeSlot(TimeTable timetable, TimeSlot newSlot) {
        TimeSlot[] slots = timetable.getSlots();

        for (int i = 0; i < timetable.getCount(); i++) {
            if (slots[i].overlaps(newSlot)) {
                System.out.println("Professor has a timetable clash.");
                return false;
            }

            if (slots[i].getDay().equalsIgnoreCase(newSlot.getDay())
                && slots[i].getRoom().equalsIgnoreCase(newSlot.getRoom())
                && slots[i].overlaps(newSlot)) {
                System.out.println("Room is already occupied.");
                return false;
            }
        }

        if (timetable.addSlot(newSlot)) {
            System.out.println("Timetable slot added successfully.");
            return true;
        }

        System.out.println("Timetable is full.");
        return false;
    }
}