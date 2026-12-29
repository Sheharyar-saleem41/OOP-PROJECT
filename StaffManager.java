/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cyberfaculty;

import java.util.ArrayList;
import java.util.Collections;

public class StaffManager {
    private Repository<Staff> repository = new Repository<>();

    public boolean addStaff(Staff staff) {
        return repository.add(staff);
    }

    public Staff findById(String id) {
        for (Staff s : repository.getAll()) {
            if (s.getId().equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null;
    }

    public boolean removeStaff(String id) {
        Staff staff = findById(id);
        return staff != null && repository.remove(staff);
    }

    public void displayAll() {
        ArrayList<Staff> list = repository.getAll();
        if (list.isEmpty()) {
            System.out.println("No staff available.");
            return;
        }
        // Sorting uses compareTo
        Collections.sort(list); // uses compareTo (lowest pay first)
        for (Staff s : list) {
            // POLYMORPHISM
            s.displayProfile(); // polymorphic call
            // DOWNCASTING after an instanceof check
            if (s instanceof VisitingFaculty) {
                VisitingFaculty v = (VisitingFaculty) s; // downcasting
                System.out.println("Teaching Hours: " + v.getHours());
            } else if (s instanceof LabInstructor) {
                LabInstructor l = (LabInstructor) s;
                System.out.println("Labs: " + l.getLabs());
            }
            System.out.println("----------------");
        }
    }

    public void search(String keyword) {
        ArrayList<Staff> found = repository.search(keyword);
        if (found.isEmpty()) {
            System.out.println("No matching staff.");
        }
        for (Staff s : found) {
            System.out.println(s);
        }
    }

    public void previewRaise(double percent) {
        for (Staff s : repository.getAll()) {
            Staff raised = s.copyWithRaise(percent);
            System.out.println(s.getReportLine() + " -> "
                    + String.format("%.2f", raised.calculatePay()));
        }
    }

    public void displayStatistics() {
        ArrayList<Double> pays = new ArrayList<>();
        ArrayList<Pair<String, Double>> named = new ArrayList<>();
        for (Staff s : repository.getAll()) {
            pays.add(s.calculatePay());
            named.add(new Pair<>(s.getStaffType() + " " + s.getId(),
                    s.calculatePay()));
        }
        if (pays.isEmpty()) {
            System.out.println("No staff available.");
            return;
        }
        StatisticsCalculator<Double> calc = new StatisticsCalculator<>();
        System.out.println("Total Staff: " + pays.size());
        System.out.println("Total Pay: " + calc.total(pays));
        System.out.println("Average Pay: " + calc.average(pays));
        System.out.println("Highest Pay -> " + calc.highest(named));
    }

    public Repository<Staff> getRepository() {
        return repository;
    }
}
