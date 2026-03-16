package library_db;

import javax.swing.JOptionPane;
import java.sql.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class IssueService {

    // 🔹 Issue Book
    public static void issueBook(int userId, int bookId) {

        try {

            Connection con = DBConnection.getConnection();

            // Check book quantity
            String check = "SELECT quantity FROM books WHERE id=?";
            PreparedStatement ps1 = con.prepareStatement(check);
            ps1.setInt(1, bookId);

            ResultSet rs = ps1.executeQuery();

            if (rs.next() && rs.getInt("quantity") > 0) {

                LocalDate issueDate = LocalDate.now();
                LocalDate dueDate = issueDate.plusDays(7); // 7 days return period

                // Insert issue record
                String issue =
                        "INSERT INTO issued_books(user_id, book_id, issue_date, due_date, fine) VALUES(?,?,?,?,0)";

                PreparedStatement ps2 = con.prepareStatement(issue);

                ps2.setInt(1, userId);
                ps2.setInt(2, bookId);
                ps2.setDate(3, Date.valueOf(issueDate));
                ps2.setDate(4, Date.valueOf(dueDate));

                ps2.executeUpdate();

                // Reduce book quantity
                String update = "UPDATE books SET quantity = quantity - 1 WHERE id=?";
                PreparedStatement ps3 = con.prepareStatement(update);
                ps3.setInt(1, bookId);
                ps3.executeUpdate();

                JOptionPane.showMessageDialog(null,
                        "Book Issued Successfully!\n\n" +
                                "Issue Date: " + issueDate +
                                "\nDue Date: " + dueDate +
                                "\nReturn within 7 days to avoid fine.");

            } else {

                JOptionPane.showMessageDialog(null,
                        "Book not available!");

            }

            con.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null,
                    "Error: " + e.getMessage());

        }
    }


    // 🔹 Return Book
    public static void returnBook(int userId, int bookId) {

        try {

            Connection con = DBConnection.getConnection();

            LocalDate returnDate = LocalDate.now();

            String getIssue =
                    "SELECT due_date FROM issued_books WHERE user_id=? AND book_id=? AND return_date IS NULL";

            PreparedStatement ps1 = con.prepareStatement(getIssue);
            ps1.setInt(1, userId);
            ps1.setInt(2, bookId);

            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {

                LocalDate dueDate = rs.getDate("due_date").toLocalDate();

                long lateDays = ChronoUnit.DAYS.between(dueDate, returnDate);

                int fine = 0;

                if (lateDays > 0) {

                    fine = (int) lateDays * 5; // ₹5 per day

                }

                // Update return record
                String updateReturn =
                        "UPDATE issued_books SET return_date=?, fine=? WHERE user_id=? AND book_id=? AND return_date IS NULL";

                PreparedStatement ps2 = con.prepareStatement(updateReturn);

                ps2.setDate(1, Date.valueOf(returnDate));
                ps2.setInt(2, fine);
                ps2.setInt(3, userId);
                ps2.setInt(4, bookId);

                ps2.executeUpdate();

                // Increase book quantity
                String updateBook =
                        "UPDATE books SET quantity = quantity + 1 WHERE id=?";

                PreparedStatement ps3 = con.prepareStatement(updateBook);
                ps3.setInt(1, bookId);
                ps3.executeUpdate();

                if (fine > 0) {

                    JOptionPane.showMessageDialog(null,
                            "Book Returned Successfully!\n\n" +
                                    "Late Return!\nFine: ₹" + fine);

                } else {

                    JOptionPane.showMessageDialog(null,
                            "Book Returned Successfully!\nNo Fine.");

                }

            } else {

                JOptionPane.showMessageDialog(null,
                        "No active issue record found!");

            }

            con.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null,
                    "Error: " + e.getMessage());

        }
    }
}
