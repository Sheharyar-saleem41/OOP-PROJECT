/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cyberfaculty;

public class TimeSlot {
    private String day;
    private int startTime;
    private int endTime;
    private String room;
    // ASSOCIATION: a time slot has a Course
    private Course course;

    public TimeSlot(String day, int startTime, int endTime,
                    String room, Course course) {
        this.day = day;
        this.startTime = startTime;
        this.endTime = endTime;
        this.room = room;
        this.course = course;
    }

    // Passing an object to a method
    public boolean overlaps(TimeSlot other) {
        return day.equalsIgnoreCase(other.day)
            && startTime < other.endTime
            && other.startTime < endTime;
    }

    public void displaySlot() {
        System.out.println("Day: " + day);
        System.out.println("Time: " + startTime + ":00 - "
                           + endTime + ":00");
        System.out.println("Room: " + room);
        System.out.println("Course: " + course.getTitle());
        System.out.println("----------------");
    }

    public String getDay() {
        return day;
    }

    public String getRoom() {
        return room;
    }
}