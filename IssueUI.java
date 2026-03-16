package library_db;

import javax.swing.*;

public class IssueUI extends JFrame {

    JTextField userField, bookField;

    public IssueUI() {

        setTitle("Issue Book");
        setSize(320, 230);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel uLabel = new JLabel("User ID:");
        uLabel.setBounds(30, 40, 100, 25);
        add(uLabel);

        userField = new JTextField();
        userField.setBounds(120, 40, 140, 25);
        add(userField);

        JLabel bLabel = new JLabel("Book ID:");
        bLabel.setBounds(30, 80, 100, 25);
        add(bLabel);

        bookField = new JTextField();
        bookField.setBounds(120, 80, 140, 25);
        add(bookField);

        JButton issueBtn = new JButton("Issue");
        issueBtn.setBounds(90, 130, 120, 30);
        add(issueBtn);

        issueBtn.addActionListener(e -> {

            try {

                int userId = Integer.parseInt(userField.getText().trim());
                int bookId = Integer.parseInt(bookField.getText().trim());

                // Call IssueService to issue the book
                IssueService.issueBook(userId, bookId);

                // Clear fields
                userField.setText("");
                bookField.setText("");

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(this,
                        "Please enter valid numeric IDs!");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                        "Error: " + ex.getMessage());

            }

        });

        setVisible(true);
    }
}
