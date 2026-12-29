/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cyberfaculty;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Collections;
import javax.swing.*;

public class PublicationPanel extends JPanel {
    private Repository<Publication> repository;
    private String author;

    private JTextField titleField = new JTextField(14);
    private JTextField yearField = new JTextField(5);
    private JTextField searchField = new JTextField(12);
    private JButton addButton = new JButton("Add");
    private JCheckBox boldBox = new JCheckBox("Bold text");
    private JTextArea area = new JTextArea();

    public PublicationPanel(Repository<Publication> repository,
                            String author) {
        this.repository = repository;
        this.author = author;
        // LAYOUT MANAGERS: BorderLayout, FlowLayout, GridLayout
        setLayout(new BorderLayout(5, 5));

        JPanel addRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
        addRow.add(new JLabel("Title:"));
        addRow.add(titleField);
        addRow.add(new JLabel("Year:"));
        addRow.add(yearField);
        addRow.add(addButton);

        JPanel searchRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchRow.add(new JLabel("Search:"));
        searchRow.add(searchField);
        searchRow.add(boldBox);

        JPanel top = new JPanel(new GridLayout(2, 1));
        top.add(addRow);
        top.add(searchRow);

        area.setEditable(false);
        add(top, BorderLayout.NORTH);
        add(new JScrollPane(area), BorderLayout.CENTER);

        addButton.addActionListener(new AddHandler());
        boldBox.addItemListener(new BoldHandler());
        // KEY EVENT: live search
        searchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                refresh();
            }
        });
        refresh();
    }

    public void refresh() {
        ArrayList<Publication> list =
                repository.search(searchField.getText().trim());
        Collections.sort(list);
        StringBuilder text = new StringBuilder();
        for (Publication p : list) {
            text.append(p.getReportLine()).append("\n");
        }
        area.setText(text.toString());
    }

    // ACTION EVENT
    private class AddHandler implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String title = titleField.getText().trim();
            try {
                int year = Integer.parseInt(yearField.getText().trim());
                if (title.isEmpty() || year < 1900 || year > 2100) {
                    message("Enter a title and a year from 1900 to 2100.");
                } else if (!repository.add(
                        new Publication(title, author, year))) {
                    message("This publication already exists.");
                } else {
                    titleField.setText("");
                    yearField.setText("");
                    refresh();
                }
            } catch (NumberFormatException ex) {
                message("Year must be a number.");
            }
        }

        private void message(String text) {
            JOptionPane.showMessageDialog(PublicationPanel.this, text);
        }
    }

    // ITEM EVENT
    private class BoldHandler implements ItemListener {
        @Override
        public void itemStateChanged(ItemEvent e) {
            int style = boldBox.isSelected() ? Font.BOLD : Font.PLAIN;
            area.setFont(area.getFont().deriveFont(style));
        }
    }
}
