/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cyberfaculty;

public class VisitingFaculty extends Staff {
    private static final long serialVersionUID = 1L;

    private int hours;
    private double hourlyRate;

    public VisitingFaculty(String name, String id, String email,
                           String phone, int hours, double hourlyRate) {
        super(name, id, email, phone);
        this.hours = hours;
        this.hourlyRate = hourlyRate;
    }

    // POLYMORPHISM: own pay formula
    @Override
    public double calculatePay() {
        return hours * hourlyRate;
    }

    @Override
    public String getStaffType() {
        return "Visiting Faculty";
    }

    public int getHours() {
        return hours;
    }

    // COVARIANT RETURN TYPE
    @Override
    public VisitingFaculty copyWithRaise(double percent) {
        return new VisitingFaculty(name, id, email, phone, hours,
                hourlyRate * (1 + percent / 100));
    }
}
