/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cyberfaculty;

import java.io.Serializable;

// ABSTRACT CLASS with INHERITANCE and MULTIPLE INTERFACES
public abstract class Staff extends Person
        implements Searchable, Comparable<Staff>, Serializable {

    private static final long serialVersionUID = 1L;

    public Staff(String name, String id, String email, String phone) {
        super(name, id, email, phone);
    }

    // ABSTRACT METHODS
    public abstract double calculatePay();

    public abstract String getStaffType();

    // Subclasses return their own type (covariant return type)
    public abstract Staff copyWithRaise(double percent);

    public String getId() {
        return id;
    }

    @Override
    public void displayProfile() {
        super.displayProfile();
        System.out.println("Staff Type: " + getStaffType());
        System.out.println("Pay: " + CURRENCY + " " + calculatePay());
    }

    @Override
    public String getReportLine() {
        return id + " | " + name + " | " + getStaffType()
                + " | " + CURRENCY + " " + calculatePay();
    }

    @Override
    public boolean matches(String keyword) {
        return getReportLine().toLowerCase()
                .contains(keyword.toLowerCase());
    }

    // Comparable interface: sorting by pay
    @Override
    public int compareTo(Staff other) {
        return Double.compare(calculatePay(), other.calculatePay());
    }

    // OVERRIDING Object methods
    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return other instanceof Staff
                && id.equalsIgnoreCase(((Staff) other).id);
    }

    @Override
    public int hashCode() {
        return id.toLowerCase().hashCode();
    }

    @Override
    public String toString() {
        return getReportLine();
    }
}
