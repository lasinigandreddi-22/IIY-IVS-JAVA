package library_db;

import java.util.Scanner;

public class AdminMenu {

    public static void adminMenu() {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Delete Book");
            System.out.println("4. Update Quantity");
            System.out.println("5. Logout");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    sc.nextLine();

                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();

                    BookService.addBook(title, author, qty);
                    break;

                case 2:
                    BookService.viewBooks();
                    break;

                case 3:

                    System.out.print("Enter Book ID to delete: ");
                    int id = sc.nextInt();

                    BookService.deleteBook(id);
                    break;

                case 4:

                    System.out.print("Enter Book ID: ");
                    int bookId = sc.nextInt();

                    System.out.print("Enter New Quantity: ");
                    int quantity = sc.nextInt();

                    BookService.updateQuantity(bookId, quantity);
                    break;

                case 5:
                    System.out.println("Logging out...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
