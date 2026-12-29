/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cyberfaculty;

// ABSTRACT CLASS that implements an INTERFACE
public abstract class FacultyRequest
        implements Searchable, java.io.Serializable {
    private static final long serialVersionUID = 1L;
    protected int requestId;
    protected String professorName;
    protected String description;
    protected String status;

    public FacultyRequest(int requestId, String professorName,
                          String description) {
        this.requestId = requestId;
        this.professorName = professorName;
        this.description = description;
        status = "Pending";
    }

    // ABSTRACT METHOD: every child must implement it
    public abstract void processRequest(boolean approved);

    public void displayRequest() {
        System.out.println("Request ID: " + requestId);
        System.out.println("Professor: " + professorName);
        System.out.println("Description: " + description);
        System.out.println("Status: " + status);
    }

    // INTERFACE method implementation
    @Override
    public String getReportLine() {
        return requestId + " | " + getClass().getSimpleName() + " | "
                + professorName + " | " + status;
    }

    @Override
    public boolean matches(String keyword) {
        return getReportLine().toLowerCase()
                .contains(keyword.toLowerCase());
    }

    public String getStatus() {
        return status;
    }
}
