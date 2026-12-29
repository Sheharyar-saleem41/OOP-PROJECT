/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cyberfaculty;

public class WorkLoadReport {
    private int teachingHours;
    private int extraTasks;

    public WorkLoadReport(int teachingHours) {
        this.teachingHours = teachingHours;
        extraTasks = 0;
    }

    public void addExtraTasks(int hours) {
        if (hours > 0) {
            extraTasks += hours;
        }
    }

    public int calculateTotalWorkload() {
        return teachingHours + extraTasks;
    }

    public void displayReport() {
        System.out.println("Teaching Hours: " + teachingHours);
        System.out.println("Extra Task Hours: " + extraTasks);
        System.out.println("Total Workload: "
                           + calculateTotalWorkload());

        if (calculateTotalWorkload() > 40) {
            System.out.println("Warning: High workload!");
        } else {
            System.out.println("Workload is within the limit.");
        }
    }
}
