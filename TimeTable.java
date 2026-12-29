/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cyberfaculty;

public class TimeTable {
    // COMPOSITION with an array of objects
    private TimeSlot[] slots;
    private int count;

    public TimeTable() {
        slots = new TimeSlot[30];
        count = 0;
    }

    public boolean addSlot(TimeSlot slot) {
        if (count < slots.length) {
            slots[count] = slot;
            count++;
            return true;
        }
        return false;
    }

    public TimeSlot[] getSlots() {
        return slots;
    }

    public int getCount() {
        return count;
    }

    public void displayTimetable() {
        if (count == 0) {
            System.out.println("No timetable available.");
            return;
        }

        for (int i = 0; i < count; i++) {
            slots[i].displaySlot();
        }
    }
}