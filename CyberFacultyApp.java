/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package cyberfaculty;

import java.awt.GraphicsEnvironment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
import javax.swing.SwingUtilities;

public class CyberFacultyApp {

    static Scanner input = new Scanner(System.in);

    static ProfessorDirectory directory = new ProfessorDirectory();
    static RequestManager requestManager = new RequestManager();
    static TimeTableManager timetableManager = new TimeTableManager();
    static Notification notification = new Notification();

    static Deadline[] deadlines = new Deadline[50];
    static int deadlineCount = 0;

    static Professor professor;

    static StaffManager staffManager = new StaffManager();
    static Repository<Publication> publications = new Repository<>();
    static FileManager fileManager = new FileManager();

    // Program starting point
    public static void main(String[] args) {

        Department department =
            new Department("Computer Science", "CS");

        professor = new Professor(
            "Ali Ahmed", "P101",
            "ali@university.edu", "03001234567",
            "Assistant Professor", department
        );

        Admin admin = new Admin(
            "University Admin", "A101",
            "admin@university.edu", "03001112222",
            "System Administrator"
        );

        directory.addProfessor(professor);

        Course course = new Course("CSC101", "Programming", 3);

        TimeSlot slot = new TimeSlot(
            "Monday", 9, 11, "Room 101", course
        );

        timetableManager.addTimeSlot(professor.getTimetable(), slot);

        loadData();

        int choice;

        do {
            System.out.println("\n===== CYBERFACULTY =====");
            System.out.println("1. Professor Panel");
            System.out.println("2. Admin Panel");
            System.out.println("3. Open GUI");
            System.out.println("4. Exit");

            choice = readInt("Enter choice: ");

            switch (choice) {
                case 1:
                    professorMenu();
                    break;

                case 2:
                    adminMenu(admin);
                    break;

                case 3:
                    openGui();
                    break;

                case 4:
                    saveData();
                    System.out.println("Thank you for using CyberFaculty.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);
    }

    // PROFESSOR PANEL

    public static void professorMenu() {

        int choice;

        do {
            System.out.println("\n===== PROFESSOR PANEL =====");
            System.out.println("1. View Profile");
            System.out.println("2. View Timetable");
            System.out.println("3. View Salary");
            System.out.println("4. View Deadlines");
            System.out.println("5. View Workload");
            System.out.println("6. Apply for Leave");
            System.out.println("7. Submit Complaint");
            System.out.println("8. Report Salary Issue");
            System.out.println("9. Request Deadline Extension");
            System.out.println("10. Request Research Grant");
            System.out.println("11. Add Publication");
            System.out.println("12. View Publications");
            System.out.println("13. Search Publications");
            System.out.println("14. Logout");

            choice = readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    // Overridden method call
                    professor.displayProfile();
                    break;

                case 2:
                    professor.getTimetable().displayTimetable();
                    break;

                case 3:
                    professor.getSalaryRecord().displaySalary();
                    break;

                case 4:
                    viewDeadlines();
                    break;

                case 5:
                    professor.getWorkloadReport().displayReport();
                    break;

                case 6:
                    applyLeave();
                    break;

                case 7:
                    submitComplaint();
                    break;

                case 8:
                    reportSalaryIssue();
                    break;

                case 9:
                    requestDeadlineExtension();
                    break;

                case 10:
                    requestResearchGrant();
                    break;

                case 11:
                    addPublication();
                    break;

                case 12:
                    showPublications("");
                    break;

                case 13:
                    showPublications(readText("Enter keyword: "));
                    break;

                case 14:
                    System.out.println("Professor logged out.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 14);
    }

    // ADMIN PANEL

    public static void adminMenu(Admin admin) {

        int choice;

        do {
            System.out.println("\n===== ADMIN PANEL =====");
            System.out.println("1. View Admin Profile");
            System.out.println("2. View All Professors");
            System.out.println("3. View All Requests");
            System.out.println("4. Approve or Reject Request");
            System.out.println("5. Add Deadline");
            System.out.println("6. View Deadlines");
            System.out.println("7. View Staff");
            System.out.println("8. Add Staff");
            System.out.println("9. Search Staff");
            System.out.println("10. Remove Staff");
            System.out.println("11. Staff Pay Statistics");
            System.out.println("12. Preview Staff Pay Raise");
            System.out.println("13. Save Data");
            System.out.println("14. Logout");

            choice = readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    admin.displayProfile();
                    break;

                case 2:
                    directory.displayAllProfessors();
                    break;

                case 3:
                    requestManager.displayAllRequests();
                    break;

                case 4:
                    processRequest();
                    break;

                case 5:
                    addDeadline();
                    break;

                case 6:
                    viewDeadlines();
                    break;

                case 7:
                    staffManager.displayAll();
                    break;

                case 8:
                    addStaff();
                    break;

                case 9:
                    staffManager.search(readText("Enter keyword: "));
                    break;

                case 10:
                    System.out.println(
                        staffManager.removeStaff(readText("Enter staff ID: "))
                            ? "Staff removed." : "Staff not found.");
                    break;

                case 11:
                    staffManager.displayStatistics();
                    break;

                case 12:
                    staffManager.previewRaise(
                        readDouble("Enter raise percentage: "));
                    break;

                case 13:
                    saveData();
                    break;

                case 14:
                    System.out.println("Admin logged out.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 14);
    }

    // REQUEST FUNCTIONS

    public static void applyLeave() {

        System.out.print("Enter leave date: ");
        String date = input.nextLine();

        System.out.print("Enter reason: ");
        String reason = input.nextLine();

        LeaveRequest request = new LeaveRequest(
            requestManager.getCount() + 1,
            professor.getName(), date, reason
        );

        requestManager.addRequest(request);

        notification.sendNotification(
            "Your leave application has been submitted."
        );
    }

    public static void submitComplaint() {

        System.out.print("Enter complaint type: ");
        String type = input.nextLine();

        System.out.print("Enter complaint details: ");
        String details = input.nextLine();

        ComplaintRequest request = new ComplaintRequest(
            requestManager.getCount() + 1,
            professor.getName(), type, details
        );

        requestManager.addRequest(request);

        notification.sendNotification(
            "Your complaint has been submitted."
        );
    }

    public static void reportSalaryIssue() {

        double expected = readDouble("Enter expected salary: ");
        double received = readDouble("Enter received salary: ");

        SalaryIssueRequest request = new SalaryIssueRequest(
            requestManager.getCount() + 1,
            professor.getName(), expected, received
        );

        requestManager.addRequest(request);

        notification.sendNotification(
            "Your salary issue has been reported."
        );
    }

    public static void requestDeadlineExtension() {

        System.out.print("Enter deadline title: ");
        String title = input.nextLine();

        System.out.print("Enter requested new date: ");
        String date = input.nextLine();

        DeadlineExtensionRequest request =
            new DeadlineExtensionRequest(
                requestManager.getCount() + 1,
                professor.getName(), title, date
            );

        requestManager.addRequest(request);

        notification.sendNotification(
            "Your extension request has been submitted."
        );
    }

    // ADMIN FUNCTIONS

    public static void processRequest() {

        requestManager.displayAllRequests();

        if (requestManager.getCount() == 0) {
            return;
        }

        int number = readInt("Enter request number (starting from 1): ");
        int decision = readInt("Enter 1 to approve or 0 to reject: ");

        if (decision != 0 && decision != 1) {
            System.out.println("Invalid decision.");
            return;
        }

        requestManager.processRequest(number - 1, decision == 1);
    }

    public static void addDeadline() {

        if (deadlineCount >= deadlines.length) {
            System.out.println("Deadline storage is full.");
            return;
        }

        System.out.print("Enter deadline title: ");
        String title = input.nextLine();

        System.out.print("Enter due date: ");
        String date = input.nextLine();

        System.out.print("Enter deadline type: ");
        String type = input.nextLine();

        deadlines[deadlineCount++] =
            new Deadline(title, date, type);

        notification.sendNotification(
            "New academic deadline added."
        );
    }

    public static void viewDeadlines() {

        if (deadlineCount == 0) {
            System.out.println("No deadlines available.");
            return;
        }

        for (int i = 0; i < deadlineCount; i++) {
            deadlines[i].displayDeadline();
        }
    }

    // NEW FEATURES

    public static void requestResearchGrant() {
        String title = readText("Enter project title: ");
        double amount = readDouble("Enter amount: ");

        requestManager.addRequest(new ResearchGrantRequest(
            requestManager.getCount() + 1,
            professor.getName(), title, amount
        ));

        notification.sendNotification(
            "Your research grant request has been submitted."
        );
    }

    public static void addPublication() {
        String title = readText("Enter publication title: ");
        int year = readInt("Enter year: ");

        if (title.isEmpty() || year < 1900 || year > 2100) {
            System.out.println("Invalid title or year.");
        } else if (publications.add(
                new Publication(title, professor.getName(), year))) {
            System.out.println("Publication added.");
        } else {
            System.out.println("This publication already exists.");
        }
    }

    public static void showPublications(String keyword) {
        ArrayList<Publication> list = publications.search(keyword);
        if (list.isEmpty()) {
            System.out.println("No publications found.");
            return;
        }
        Collections.sort(list);
        for (Publication p : list) {
            System.out.println(p);
        }
    }

    public static void addStaff() {
        System.out.println("1. Visiting Faculty");
        System.out.println("2. Lab Instructor");
        int type = readInt("Enter type: ");
        if (type != 1 && type != 2) {
            System.out.println("Invalid type.");
            return;
        }

        String name = readText("Enter name: ");
        String id = readText("Enter ID: ");
        String email = readText("Enter email: ");
        String phone = readText("Enter phone: ");
        if (name.isEmpty() || id.isEmpty()) {
            System.out.println("Name and ID are required.");
            return;
        }

        Staff staff;
        if (type == 1) {
            int hours = readInt("Enter teaching hours: ");
            double rate = readDouble("Enter hourly rate: ");
            staff = new VisitingFaculty(name, id, email, phone, hours, rate);
        } else {
            double salary = readDouble("Enter basic salary: ");
            int labs = readInt("Enter number of labs: ");
            staff = new LabInstructor(name, id, email, phone, salary, labs);
        }

        System.out.println(staffManager.addStaff(staff)
            ? "Staff added." : "This ID already exists.");
    }

    public static void openGui() {
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("GUI is not available on this system.");
            return;
        }
        System.out.println("GUI opened. Close the window to continue.");
        try {
            SwingUtilities.invokeAndWait(() -> new CyberFacultyGUI(
                requestManager, publications, professor.getName()
            ).setVisible(true));
            saveData();
        } catch (Exception e) {
            System.out.println("Could not open the GUI.");
        }
    }

    // FILE HANDLING

    // FILE HANDLING: load saved data
    public static void loadData() {
        ArrayList<FacultyRequest> requests = fileManager.load("requests.dat");
        if (requests != null) {
            requestManager.load(requests);
        }

        ArrayList<Publication> saved = fileManager.load("publications.dat");
        if (saved != null) {
            publications.setAll(saved);
        }

        ArrayList<Staff> staff = fileManager.load("staff.dat");
        if (staff != null) {
            staffManager.getRepository().setAll(staff);
        } else {
            staffManager.addStaff(new VisitingFaculty("Sara Khan", "V101",
                "sara@university.edu", "03002223333", 20, 2500));
            staffManager.addStaff(new LabInstructor("Bilal Shah", "L101",
                "bilal@university.edu", "03004445555", 50000, 3));
        }

        ArrayList<Deadline> dates = fileManager.load("deadlines.dat");
        if (dates == null) {
            deadlines[deadlineCount++] =
                new Deadline("Result Submission", "25-11-2026", "Academic");
        } else {
            for (Deadline d : dates) {
                if (deadlineCount < deadlines.length) {
                    deadlines[deadlineCount++] = d;
                }
            }
        }
    }

    public static void saveData() {
        ArrayList<Deadline> dates = new ArrayList<>();
        for (int i = 0; i < deadlineCount; i++) {
            dates.add(deadlines[i]);
        }
        boolean ok = fileManager.save("requests.dat", requestManager.toList());
        ok &= fileManager.save("publications.dat", publications.getAll());
        ok &= fileManager.save("staff.dat",
            staffManager.getRepository().getAll());
        ok &= fileManager.save("deadlines.dat", dates);
        if (ok) {
            System.out.println("Data saved.");
        }
    }

    // SAFE INPUT

    public static String readText(String prompt) {
        System.out.print(prompt);
        return input.nextLine().trim();
    }

    // EXCEPTION HANDLING for wrong input
    public static int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readText(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    public static double readDouble(String prompt) {
        while (true) {
            try {
                double value = Double.parseDouble(readText(prompt));
                if (value >= 0 && Double.isFinite(value)) {
                    return value;
                }
            } catch (NumberFormatException e) {
                // ask again
            }
            System.out.println("Please enter a valid positive number.");
        }
    }
}
