import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Login {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("Select Role:");
        System.out.println("1. Admin");
        System.out.println("2. Student");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Username:");
        String username = sc.nextLine();

        System.out.println("Enter Password:");
        String password = sc.nextLine();

        String table = "";

        if (choice == 1) {
            table = "admin";
        } else if (choice == 2) {
            table = "student";
        } else {
            System.out.println("Invalid Choice");
            return;
        }

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM " + table + " WHERE username=? AND password=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("\nLogin Successful!");

                if (choice == 1) {
                    adminMenu(con);
                } else {
                    studentMenu(con);
                }

            } else {
                System.out.println("Invalid Username or Password!");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // ------------------ ADMIN MENU ------------------

    public static void adminMenu(Connection con) {

        while (true) {
            System.out.println("\n--- Admin Dashboard ---");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Delete Book");
            System.out.println("4. Logout");

            int option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1:
                    addBook(con);
                    break;
                case 2:
                    viewBooks(con);
                    break;
                case 3:
                    deleteBook(con);
                    break;
                case 4:
                    System.out.println("Logged Out!");
                    return;
                default:
                    System.out.println("Invalid Option");
            }
        }
    }

    // ------------------ STUDENT MENU ------------------

    public static void studentMenu(Connection con) {

        while (true) {
            System.out.println("\n--- Student Dashboard ---");
            System.out.println("1. View Books");
            System.out.println("2. Issue Book");
            System.out.println("3. Logout");

            int option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1:
                    viewBooks(con);
                    break;
                case 2:
                    issueBook(con);
                    break;
                case 3:
                    System.out.println("Logged Out!");
                    return;
                default:
                    System.out.println("Invalid Option");
            }
        }
    }

    // ------------------ VIEW BOOKS ------------------

    public static void viewBooks(Connection con) {

        try {
            String query = "SELECT * FROM books";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- Book List ---");

            while (rs.next()) {
                System.out.println(
                        "ID: " + rs.getInt("id") +
                        " | Title: " + rs.getString("title") +
                        " | Author: " + rs.getString("author") +
                        " | Quantity: " + rs.getInt("quantity")
                );
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // ---------------- ADD BOOK ----------------

    public static void addBook(Connection con) {

        try {
            System.out.println("Enter Book Title:");
            String title = sc.nextLine();

            System.out.println("Enter Author:");
            String author = sc.nextLine();

            System.out.println("Enter Quantity:");
            int quantity = sc.nextInt();
            sc.nextLine();

            String query = "INSERT INTO books(title, author, quantity) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, title);
            ps.setString(2, author);
            ps.setInt(3, quantity);

            ps.executeUpdate();

            System.out.println("Book Added Successfully!");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // ---------------- DELETE BOOK ----------------

    public static void deleteBook(Connection con) {

        try {
            System.out.println("Enter Book ID to Delete:");
            int id = sc.nextInt();
            sc.nextLine();

            String query = "DELETE FROM books WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Book Deleted Successfully!");
            else
                System.out.println("Book Not Found!");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // ---------------- ISSUE BOOK ----------------

    public static void issueBook(Connection con) {

        try {
            System.out.println("Enter Book ID to Issue:");
            int id = sc.nextInt();
            sc.nextLine();

            String checkQuery = "SELECT quantity FROM books WHERE id=?";
            PreparedStatement ps = con.prepareStatement(checkQuery);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int quantity = rs.getInt("quantity");

                if (quantity > 0) {

                    String updateQuery = "UPDATE books SET quantity=quantity-1 WHERE id=?";
                    PreparedStatement ps2 = con.prepareStatement(updateQuery);
                    ps2.setInt(1, id);
                    ps2.executeUpdate();

                    System.out.println("Book Issued Successfully!");
                } else {
                    System.out.println("Book Out of Stock!");
                }

            } else {
                System.out.println("Book Not Found!");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
