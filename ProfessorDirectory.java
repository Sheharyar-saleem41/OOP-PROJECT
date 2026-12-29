/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cyberfaculty;

public class ProfessorDirectory {
    // Array of objects
    private Professor[] professors;
    private int count;

    public ProfessorDirectory() {
        professors = new Professor[50];
        count = 0;
    }

    public void addProfessor(Professor p) {
        if (count < professors.length) {
            professors[count] = p;
            count++;
            System.out.println("Professor added successfully.");
        } else {
            System.out.println("Directory is full.");
        }
    }

    public void displayAllProfessors() {
        for (int i = 0; i < count; i++) {
            professors[i].displayProfile();
            System.out.println("----------------");
        }
    }

    public Professor searchProfessor(String id) {
        for (int i = 0; i < count; i++) {
            if (professors[i].getId().equals(id)) {
                return professors[i];
            }
        }
        return null;
    }
}
