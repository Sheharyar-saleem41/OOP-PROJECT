/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cyberfaculty;



    // INHERITANCE: Professor is a Person
    public class Professor extends Person {
    private String designation;
    // AGGREGATION: the Department object is received from outside
    private Department department;
    private TimeTable timetable;
    private SalaryRecord salaryRecord;
    private WorkLoadReport workloadReport;

    public Professor(String name, String id, String email,
                     String phone, String designation,
                     Department department) {

        super(name, id, email, phone);
        this.designation = designation;
        this.department = department;
        // COMPOSITION: these objects are created and owned by Professor
        timetable = new TimeTable();
        salaryRecord = new SalaryRecord(80000, 10000, 5000);
        workloadReport = new WorkLoadReport(10);
    }

    // METHOD OVERRIDING
    public void displayProfile() {
        super.displayProfile();
        System.out.println("Designation: " + designation);
        System.out.println("Department: " + department.getName());
    }

    public TimeTable getTimetable() {
        return timetable;
    }

    public SalaryRecord getSalaryRecord() {
        return salaryRecord;
    }

    public WorkLoadReport getWorkloadReport() {
        return workloadReport;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }
}

