package library_db;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class OverdueBooksUI extends JFrame {

    JTable table;
    DefaultTableModel model;

    public OverdueBooksUI() {

        setTitle("Overdue Books Dashboard");
        setSize(600,400);
        setLocationRelativeTo(null);

        model = new DefaultTableModel();

        model.addColumn("User ID");
        model.addColumn("Book ID");
        model.addColumn("Issue Date");
        model.addColumn("Due Date");
        model.addColumn("Fine");

        table = new JTable(model);

        add(new JScrollPane(table), BorderLayout.CENTER);

        loadData();

        setVisible(true);
    }

    void loadData() {

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                    "SELECT user_id, book_id, issue_date, due_date, fine " +
                            "FROM issued_books " +
                            "WHERE due_date < CURDATE() AND return_date IS NULL";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while(rs.next()) {

                model.addRow(new Object[]{
                        rs.getInt("user_id"),
                        rs.getInt("book_id"),
                        rs.getDate("issue_date"),
                        rs.getDate("due_date"),
                        rs.getInt("fine")
                });
            }

            con.close();

        } catch(Exception e) {

            JOptionPane.showMessageDialog(this,e.getMessage());

        }
    }
}
