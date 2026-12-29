/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cyberfaculty;

public class LabInstructor extends Staff {
    private static final long serialVersionUID = 1L;

    private double basicSalary;
    private int labs;

    public LabInstructor(String name, String id, String email,
                         String phone, double basicSalary, int labs) {
        super(name, id, email, phone);
        this.basicSalary = basicSalary;
        this.labs = labs;
    }

    // POLYMORPHISM: own pay formula
    @Override
    public double calculatePay() {
        return basicSalary + labs * LAB_ALLOWANCE;
    }

    @Override
    public String getStaffType() {
        return "Lab Instructor";
    }

    public int getLabs() {
        return labs;
    }

    // COVARIANT RETURN TYPE
    @Override
    public LabInstructor copyWithRaise(double percent) {
        return new LabInstructor(name, id, email, phone,
                basicSalary * (1 + percent / 100), labs);
    }
}
