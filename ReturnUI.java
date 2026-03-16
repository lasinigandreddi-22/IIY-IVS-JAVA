package library_db;

import javax.swing.*;

public class ReturnUI extends JFrame {

    JTextField userField, bookField;

    public ReturnUI() {

        setTitle("Return Book");
        setSize(300, 220);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel uLabel = new JLabel("User ID:");
        uLabel.setBounds(30, 40, 100, 25);
        add(uLabel);

        userField = new JTextField();
        userField.setBounds(120, 40, 120, 25);
        add(userField);

        JLabel bLabel = new JLabel("Book ID:");
        bLabel.setBounds(30, 80, 100, 25);
        add(bLabel);

        bookField = new JTextField();
        bookField.setBounds(120, 80, 120, 25);
        add(bookField);

        JButton returnBtn = new JButton("Return");
        returnBtn.setBounds(80, 130, 120, 30);
        add(returnBtn);

        returnBtn.addActionListener(e -> {

            try {

                int userId = Integer.parseInt(userField.getText().trim());
                int bookId = Integer.parseInt(bookField.getText().trim());

                // Call correct service
                IssueService.returnBook(userId, bookId);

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
