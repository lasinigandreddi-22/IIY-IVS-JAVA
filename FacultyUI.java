package library_db;

import javax.swing.*;

public class FacultyUI extends JFrame {

    public FacultyUI() {

        setTitle("Faculty Dashboard");
        setSize(400, 300);
        setLocationRelativeTo(null);

        JLabel label = new JLabel("Welcome Faculty", JLabel.CENTER);
        add(label);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
}
