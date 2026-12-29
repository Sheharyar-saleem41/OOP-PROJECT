/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cyberfaculty;

public class SalaryRecord {
    // ENCAPSULATION
    private double basicSalary;
    private double allowance;
    private double deductions;

    public SalaryRecord(double basicSalary,
                        double allowance, double deductions) {
        this.basicSalary = basicSalary;
        this.allowance = allowance;
        this.deductions = deductions;
    }

    public double calculateNetSalary() {
        return basicSalary + allowance - deductions;
    }

    public void displaySalary() {
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Allowance: " + allowance);
        System.out.println("Deductions: " + deductions);
        System.out.println("Net Salary: " + calculateNetSalary());
    }
}