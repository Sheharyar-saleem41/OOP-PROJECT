/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cyberfaculty;

public class LeaveRequest extends FacultyRequest {
    private static final long serialVersionUID = 1L;
    private String leaveDate;
    private String reason;

    public LeaveRequest(int id, String professor,
                        String leaveDate, String reason) {
        super(id, professor, reason);
        this.leaveDate = leaveDate;
        this.reason = reason;
    }

    // METHOD OVERRIDING of the abstract method
    @Override
    public void processRequest(boolean approved) {
        if (approved) {
            status = "Approved";
        } else {
            status = "Rejected";
        }
    }

    @Override
    public void displayRequest() {
        super.displayRequest();
        System.out.println("Leave Date: " + leaveDate);
        System.out.println("Reason: " + reason);
    }
}