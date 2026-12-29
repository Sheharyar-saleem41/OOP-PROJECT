/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cyberfaculty;


// INHERITANCE: base (parent) class of Admin, Professor and Staff
public class Person implements java.io.Serializable {
    // FILE HANDLING: Serializable lets objects be saved in a file
    private static final long serialVersionUID = 1L;
   
    // ENCAPSULATION: protected data is shared with child classes
    protected String name;
    protected String id;
    protected String email;
    protected String phone;

    public Person(String name, String id, String email, String phone) {
        this.name = name;
        this.id = id;
        this.email = email;
        this.phone = phone;
    }

    public void displayProfile() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
    }
}

