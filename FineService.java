package library_db;

import javax.swing.*;
import java.sql.*;

public class FineService {

    public static void checkFine(int userId) {

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                    "SELECT SUM(fine) AS total FROM issued_books WHERE user_id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                double total = rs.getDouble("total");

                JOptionPane.showMessageDialog(null,
                        "Total Fine: ₹" + total);
            }

            con.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null,
                    "Error: " + e);
        }
    }
}
