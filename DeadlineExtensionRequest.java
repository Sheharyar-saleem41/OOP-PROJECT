/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cyberfaculty;

public class DeadlineExtensionRequest extends FacultyRequest {
    private static final long serialVersionUID = 1L;
    private String deadlineTitle;
    private String requestedDate;

    public DeadlineExtensionRequest(int id, String professor,
                                    String deadlineTitle,
                                    String requestedDate) {
        super(id, professor, "Deadline extension request");
        this.deadlineTitle = deadlineTitle;
        this.requestedDate = requestedDate;
    }

    // METHOD OVERRIDING of the abstract method
    @Override
    public void processRequest(boolean approved) {
        if (approved) {
            status = "Extension Approved";
        } else {
            status = "Extension Rejected";
        }
    }

    @Override
    public void displayRequest() {
        super.displayRequest();
        System.out.println("Deadline: " + deadlineTitle);
        System.out.println("Requested New Date: " + requestedDate);
    }
}
