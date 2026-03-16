package library_db;

import java.util.Scanner;

public class StudentMenu {

    public static void studentMenu() {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n--- STUDENT MENU ---");
            System.out.println("1. View Books");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Logout");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    BookService.viewBooks();
                    break;

                case 2:
                    System.out.print("Enter User ID: ");
                    int userId1 = sc.nextInt();

                    System.out.print("Enter Book ID: ");
                    int bookId1 = sc.nextInt();

                    IssueService.issueBook(userId1, bookId1);
                    break;

                case 3:
                    System.out.print("Enter User ID: ");
                    int userId2 = sc.nextInt();

                    System.out.print("Enter Book ID: ");
                    int bookId2 = sc.nextInt();

                    IssueService.returnBook(userId2, bookId2);
                    break;

                case 4:
                    System.out.println("Logging out...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
