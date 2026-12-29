/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cyberfaculty;

// FILE HANDLING: Serializable object
public class Deadline implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    private String title;
    private String dueDate;
    private String type;

    public Deadline(String title, String dueDate, String type) {
        this.title = title;
        this.dueDate = dueDate;
        this.type = type;
    }

    public void displayDeadline() {
        System.out.println("Title: " + title);
        System.out.println("Due Date: " + dueDate);
        System.out.println("Type: " + type);
        System.out.println("----------------");
    }
}