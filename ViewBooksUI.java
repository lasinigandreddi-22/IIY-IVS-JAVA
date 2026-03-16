package library_db;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.ResultSet;

public class ViewBooksUI extends JFrame {

    JTable table;
    DefaultTableModel model;

    public ViewBooksUI() {

        setTitle("Available Books");
        setSize(500, 400);
        setLocationRelativeTo(null);

        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{"ID", "Title", "Author", "Quantity"});

        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane);

        loadBooks();

        setVisible(true);
    }

    private void loadBooks() {
        try {
            ResultSet rs = BookService.getAvailableBooks();

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("quantity")
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading books: " + e);
        }
    }
}
