/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cyberfaculty;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

// Modal window: the console menu waits until this window is closed
// GUI window (inherits JDialog)
public class CyberFacultyGUI extends JDialog {
    // CardLayout switches between panels
    private CardLayout cards = new CardLayout();
    private JPanel content = new JPanel(cards);
    private JButton requestsButton = new JButton("Requests");
    private JButton publicationsButton = new JButton("Publications");
    private JButton closeButton = new JButton("Close");
    private JLabel statusLabel = new JLabel("Welcome to CyberFaculty");

    public CyberFacultyGUI(RequestManager manager,
                           Repository<Publication> publications,
                           String professorName) {
        super((Frame) null, "CyberFaculty", true);
        setLayout(new BorderLayout(5, 5));

        JPanel buttons = new JPanel(new GridLayout(1, 3, 5, 5));
        buttons.add(requestsButton);
        buttons.add(publicationsButton);
        buttons.add(closeButton);

        content.add(new RequestPanel(manager, professorName), "requests");
        content.add(new PublicationPanel(publications, professorName),
                "publications");

        add(buttons, BorderLayout.NORTH);
        add(content, BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);

        Handler handler = new Handler();
        requestsButton.addActionListener(handler);
        publicationsButton.addActionListener(handler);
        closeButton.addActionListener(handler);
        // MOUSE EVENT
        closeButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                statusLabel.setText("Return to the console menu");
            }

            @Override
            public void mouseExited(MouseEvent e) {
                statusLabel.setText("Welcome to CyberFaculty");
            }
        });

        setSize(560, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
    }

    // EVENT HANDLING with getSource()
    private class Handler implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == requestsButton) {
                cards.show(content, "requests");
            } else if (e.getSource() == publicationsButton) {
                cards.show(content, "publications");
            } else {
                dispose();
            }
        }
    }
}
