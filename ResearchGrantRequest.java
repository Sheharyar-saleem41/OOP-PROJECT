/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cyberfaculty;

// INHERITANCE from an abstract class
public class ResearchGrantRequest extends FacultyRequest {
    private static final long serialVersionUID = 1L;

    private String projectTitle;
    private double amount;

    public ResearchGrantRequest(int id, String professor,
                                String projectTitle, double amount) {
        super(id, professor, "Research grant request");
        this.projectTitle = projectTitle;
        this.amount = amount;
    }

    // METHOD OVERRIDING of the abstract method
    @Override
    public void processRequest(boolean approved) {
        if (approved) {
            status = "Grant Approved";
        } else {
            status = "Grant Rejected";
        }
    }

    @Override
    public void displayRequest() {
        super.displayRequest();
        System.out.println("Project: " + projectTitle);
        System.out.println("Amount: " + Reportable.CURRENCY + " " + amount);
    }
}
