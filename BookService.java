package library_db;

import javax.swing.*;
import java.sql.*;

public class BookService {

    // 🔹 ADD BOOK (Used by AddBookUI)
    public static void addBook(String title, String author, int qty) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO books(title, author, quantity) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, title);
            ps.setString(2, author);
            ps.setInt(3, qty);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Book Added Successfully!");

            con.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e);
        }
    }


    // 🔹 VIEW BOOKS
    public static ResultSet viewBooks() {

        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM books";
            PreparedStatement ps = con.prepareStatement(sql);

            return ps.executeQuery();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e);
        }

        return null;
    }


    // 🔹 DELETE BOOK
    public static void deleteBook(int id) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM books WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                JOptionPane.showMessageDialog(null, "Book Deleted Successfully!");
            else
                JOptionPane.showMessageDialog(null, "Book Not Found!");

            con.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e);
        }
    }


    // 🔹 UPDATE QUANTITY
    public static void updateQuantity(int id, int qty) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "UPDATE books SET quantity=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, qty);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                JOptionPane.showMessageDialog(null, "Quantity Updated Successfully!");
            else
                JOptionPane.showMessageDialog(null, "Book Not Found!");

            con.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e);
        }
    }


    // 🔹 ISSUE BOOK
    public static void issueBook(int studentId, int bookId) {

        try {
            Connection con = DBConnection.getConnection();

            String checkSql = "SELECT quantity FROM books WHERE id=?";
            PreparedStatement ps1 = con.prepareStatement(checkSql);
            ps1.setInt(1, bookId);

            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {

                int quantity = rs.getInt("quantity");

                if (quantity > 0) {

                    Date issueDate = new Date(System.currentTimeMillis());

                    long sevenDays = 7L * 24 * 60 * 60 * 1000;
                    Date dueDate = new Date(issueDate.getTime() + sevenDays);

                    String insertSql = "INSERT INTO issued_books(student_id, book_id, issue_date, due_date) VALUES(?,?,?,?)";
                    PreparedStatement ps2 = con.prepareStatement(insertSql);

                    ps2.setInt(1, studentId);
                    ps2.setInt(2, bookId);
                    ps2.setDate(3, issueDate);
                    ps2.setDate(4, dueDate);

                    ps2.executeUpdate();

                    String updateQty = "UPDATE books SET quantity = quantity - 1 WHERE id=?";
                    PreparedStatement ps3 = con.prepareStatement(updateQty);
                    ps3.setInt(1, bookId);
                    ps3.executeUpdate();

                    JOptionPane.showMessageDialog(null,
                            "Book Issued Successfully!\nIssue Date: " + issueDate +
                                    "\nDue Date: " + dueDate);

                } else {
                    JOptionPane.showMessageDialog(null, "Book Out Of Stock!");
                }

            } else {
                JOptionPane.showMessageDialog(null, "Book Not Found!");
            }

            con.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e);
        }
    }


    // 🔹 RETURN BOOK
    public static void returnBook(int studentId, int bookId) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT due_date FROM issued_books WHERE student_id=? AND book_id=? AND return_date IS NULL";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, studentId);
            ps.setInt(2, bookId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Date dueDate = rs.getDate("due_date");
                Date returnDate = new Date(System.currentTimeMillis());

                long diff = returnDate.getTime() - dueDate.getTime();
                long lateDays = diff / (1000 * 60 * 60 * 24);

                double fine = 0;

                if (lateDays > 0) {
                    fine = lateDays * 5;
                }

                String update = "UPDATE issued_books SET return_date=?, fine=? WHERE student_id=? AND book_id=? AND return_date IS NULL";

                PreparedStatement ps2 = con.prepareStatement(update);
                ps2.setDate(1, returnDate);
                ps2.setDouble(2, fine);
                ps2.setInt(3, studentId);
                ps2.setInt(4, bookId);

                ps2.executeUpdate();

                String qtyUpdate = "UPDATE books SET quantity = quantity + 1 WHERE id=?";
                PreparedStatement ps3 = con.prepareStatement(qtyUpdate);
                ps3.setInt(1, bookId);
                ps3.executeUpdate();

                if (fine > 0) {
                    JOptionPane.showMessageDialog(null,
                            "Book Returned!\nLate by " + lateDays +
                                    " days\nFine: ₹" + fine);
                } else {
                    JOptionPane.showMessageDialog(null,
                            "Book Returned Successfully!\nNo Fine.");
                }

            } else {
                JOptionPane.showMessageDialog(null,
                        "No Active Issue Record Found!");
            }

            con.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e);
        }
    }


    // 🔹 GET AVAILABLE BOOKS
    public static ResultSet getAvailableBooks() {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT id, title, author, quantity FROM books WHERE quantity > 0";
            PreparedStatement ps = con.prepareStatement(sql);

            return ps.executeQuery();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e);
        }

        return null;
    }
}
