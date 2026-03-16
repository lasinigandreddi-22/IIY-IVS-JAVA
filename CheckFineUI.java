package library_db;

import javax.swing.*;
import java.awt.*;

public class CheckFineUI extends JFrame {

    public CheckFineUI() {

        setTitle("Check Fine");
        setSize(300,180);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3,2,10,10));

        JTextField studentField = new JTextField();
        JButton checkBtn = new JButton("Check Fine");
        JLabel result = new JLabel("");

        add(new JLabel("Student ID:"));
        add(studentField);

        add(new JLabel());
        add(checkBtn);

        add(new JLabel("Total Fine:"));
        add(result);

        checkBtn.addActionListener(e -> {

            try {

                int studentId = Integer.parseInt(studentField.getText());

                FineService.checkFine(studentId);

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this,"Invalid ID");

            }

        });

        setVisible(true);
    }
}
