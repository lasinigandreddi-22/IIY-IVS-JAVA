package library_db;

import javax.swing.*;
import java.awt.event.*;

public class StudentUI extends JFrame {

    public StudentUI() {

        setTitle("Student Dashboard");
        setSize(400, 300);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel title = new JLabel("Student Menu");
        title.setBounds(150, 20, 150, 25);
        add(title);

        JButton viewBtn = new JButton("View Books");
        viewBtn.setBounds(100, 60, 200, 30);
        add(viewBtn);

        JButton issueBtn = new JButton("Issue Book");
        issueBtn.setBounds(100, 110, 200, 30);
        add(issueBtn);

        JButton returnBtn = new JButton("Return Book");
        returnBtn.setBounds(100, 160, 200, 30);
        add(returnBtn);

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setBounds(100, 210, 200, 30);
        add(logoutBtn);

        // Button Actions
        viewBtn.addActionListener(e -> new ViewBooksUI());


        issueBtn.addActionListener(e -> new IssueUI());

        returnBtn.addActionListener(e -> new ReturnUI());

        logoutBtn.addActionListener(e -> {
            new LoginUI();
            dispose();
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
}
