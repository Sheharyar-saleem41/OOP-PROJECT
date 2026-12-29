/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cyberfaculty;

public class ComplaintRequest extends FacultyRequest {
    private static final long serialVersionUID = 1L;
    private String complaintType;

    public ComplaintRequest(int id, String professor,
                            String complaintType, String description) {
        super(id, professor, description);
        this.complaintType = complaintType;
    }

    // METHOD OVERRIDING of the abstract method
    @Override
    public void processRequest(boolean approved) {
        if (approved) {
            status = "Accepted for Resolution";
        } else {
            status = "Rejected";
        }
    }

    @Override
    public void displayRequest() {
        super.displayRequest();
        System.out.println("Complaint Type: " + complaintType);
    }
}
