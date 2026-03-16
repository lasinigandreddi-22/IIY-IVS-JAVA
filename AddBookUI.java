package library_db;

import javax.swing.*;
import java.awt.*;

public class AddBookUI extends JFrame {

    public AddBookUI() {

        setTitle("Add Book");
        setSize(300, 220);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 2, 10, 10));

        JTextField titleField = new JTextField();
        JTextField authorField = new JTextField();
        JTextField quantityField = new JTextField();

        JButton addBtn = new JButton("Add");

        add(new JLabel("Title:"));
        add(titleField);

        add(new JLabel("Author:"));
        add(authorField);

        add(new JLabel("Quantity:"));
        add(quantityField);

        add(new JLabel());
        add(addBtn);

        addBtn.addActionListener(e -> {

            try {

                String title = titleField.getText();
                String author = authorField.getText();
                int qty = Integer.parseInt(quantityField.getText());

                // Call service layer
                BookService.addBook(title, author, qty);

                dispose();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid Input!");
            }

        });

        setVisible(true);
    }
}
