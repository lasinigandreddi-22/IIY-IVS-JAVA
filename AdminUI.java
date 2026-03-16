package library_db;

import javax.swing.*;
import java.awt.*;

public class AdminUI extends JFrame {

    public AdminUI() {

        setTitle("Admin Dashboard");
        setSize(400, 600);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(10, 1, 10, 10));

        JLabel title = new JLabel("Admin Menu", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        JButton addBookBtn = new JButton("Add Book");
        JButton viewBooksBtn = new JButton("View Books");
        JButton updateBookBtn = new JButton("Update Book");
        JButton deleteBookBtn = new JButton("Delete Book");
        JButton addStudentBtn = new JButton("Add Student");
        JButton addFacultyBtn = new JButton("Add Faculty");
        JButton checkFineBtn = new JButton("Check Fine");
        JButton overdueBtn = new JButton("Overdue Books");   // ⭐ NEW BUTTON
        JButton logoutBtn = new JButton("Logout");

        add(title);
        add(addBookBtn);
        add(viewBooksBtn);
        add(updateBookBtn);
        add(deleteBookBtn);
        add(addStudentBtn);
        add(addFacultyBtn);
        add(checkFineBtn);
        add(overdueBtn);   // ⭐ ADDED
        add(logoutBtn);

        // Button Actions

        addBookBtn.addActionListener(e -> new AddBookUI());

        viewBooksBtn.addActionListener(e -> new ViewBooksUI());

        updateBookBtn.addActionListener(e -> new UpdateBookUI());

        deleteBookBtn.addActionListener(e -> new DeleteBookUI());

        addStudentBtn.addActionListener(e ->
                new AddUserUI("student")
        );

        addFacultyBtn.addActionListener(e ->
                new AddUserUI("faculty")
        );

        checkFineBtn.addActionListener(e ->
                new CheckFineUI()
        );

        overdueBtn.addActionListener(e ->   // ⭐ OPEN OVERDUE DASHBOARD
                new OverdueBooksUI()
        );

        logoutBtn.addActionListener(e -> {
            dispose();
            new LoginUI();
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
}
