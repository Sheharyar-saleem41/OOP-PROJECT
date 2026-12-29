/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cyberfaculty;


public class SalaryIssueRequest extends FacultyRequest {
    private static final long serialVersionUID = 1L;
    private double expectedSalary;
    private double receivedSalary;

    public SalaryIssueRequest(int id, String professor,
                              double expectedSalary,
                              double receivedSalary) {
        super(id, professor, "Salary discrepancy");
        this.expectedSalary = expectedSalary;
        this.receivedSalary = receivedSalary;
    }

    // METHOD OVERRIDING of the abstract method
    @Override
    public void processRequest(boolean approved) {
        if (approved) {
            status = "Salary Issue Verified";
        } else {
            status = "Issue Not Verified";
        }
    }

    @Override
    public void displayRequest() {
        super.displayRequest();
        System.out.println("Expected Salary: " + expectedSalary);
        System.out.println("Received Salary: " + receivedSalary);
        System.out.println("Difference: "
                           + (expectedSalary - receivedSalary));
    }
}