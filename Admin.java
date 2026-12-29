/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cyberfaculty;

// INHERITANCE: Admin is a Person
public class Admin extends Person {
    private String role;

    public Admin(String name, String id, String email,
                 String phone, String role) {
        // super() calls the parent constructor
        super(name, id, email, phone);
        this.role = role;
    }

    // METHOD OVERRIDING
    public void displayProfile() {
        super.displayProfile();
        System.out.println("Admin Role: " + role);
    }
}