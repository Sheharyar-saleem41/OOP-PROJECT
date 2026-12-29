/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cyberfaculty;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

// GUI panel (inherits JPanel)
public class RequestPanel extends JPanel {
    private RequestManager manager;
    private String professorName;

    private JRadioButton leaveButton = new JRadioButton("Leave", true);
    private JRadioButton complaintButton = new JRadioButton("Complaint");
    private JLabel firstLabel = new JLabel("Leave date:");
    private JTextField firstField = new JTextField(15);
    private JTextField detailsField = new JTextField(15);
    private JButton submitButton = new JButton("Submit");
    private JTextArea area = new JTextArea();

    public RequestPanel(RequestManager manager, String professorName) {
        this.manager = manager;
        this.professorName = professorName;
        // LAYOUT MANAGERS: BorderLayout and GridLayout
        setLayout(new BorderLayout(5, 5));

        ButtonGroup group = new ButtonGroup();
        group.add(leaveButton);
        group.add(complaintButton);

        JPanel form = new JPanel(new GridLayout(4, 2, 5, 5));
        form.add(leaveButton);
        form.add(complaintButton);
        form.add(firstLabel);
        form.add(firstField);
        form.add(new JLabel("Reason / details:"));
        form.add(detailsField);
        form.add(new JLabel());
        form.add(submitButton);

        area.setEditable(false);
        add(form, BorderLayout.NORTH);
        add(new JScrollPane(area), BorderLayout.CENTER);

        Handler handler = new Handler();
        leaveButton.addActionListener(handler);
        complaintButton.addActionListener(handler);
        submitButton.addActionListener(handler);
        refresh();
    }

    public void refresh() {
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < manager.getCount(); i++) {
            text.append(manager.getRequest(i).getReportLine()).append("\n");
        }
        area.setText(text.toString());
    }

    private void submit() {
        String first = firstField.getText().trim();
        String details = detailsField.getText().trim();
        if (first.isEmpty() || details.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill both fields.");
            return;
        }
        if (manager.isFull()) {
            JOptionPane.showMessageDialog(this, "Request storage is full.");
            return;
        }
        int id = manager.getCount() + 1;
        FacultyRequest request; // upcasting
        if (leaveButton.isSelected()) {
            // UPCASTING: child object in a parent reference
            request = new LeaveRequest(id, professorName, first, details);
        } else {
            request = new ComplaintRequest(id, professorName, first, details);
        }
        manager.addRequest(request);
        firstField.setText("");
        detailsField.setText("");
        refresh();
    }

    // EVENT HANDLING: inner class listener
    private class Handler implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == submitButton) {
                submit();
            } else {
                firstLabel.setText(leaveButton.isSelected()
                        ? "Leave date:" : "Complaint type:");
            }
        }
    }
}
