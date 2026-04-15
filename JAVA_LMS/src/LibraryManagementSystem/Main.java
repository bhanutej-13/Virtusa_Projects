package LibraryManagementSystem;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LibraryService service = new LibraryService();

        while (true) {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Register User");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Search Book By Title");
            System.out.println("6. Search Book By Author");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Enter Book ID: ");
                        int bookId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Book Title: ");
                        String title = sc.nextLine();

                        System.out.print("Enter Author Name: ");
                        String author = sc.nextLine();

                        service.addBook(new Book(bookId, title, author, false));
                        break;

                    case 2:
                        System.out.print("Enter User ID: ");
                        int userId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter User Name: ");
                        String userName = sc.nextLine();

                        service.registerUser(new User(userId, userName));
                        break;

                    case 3:
                        System.out.print("Enter Book ID: ");
                        int issueBookId = sc.nextInt();

                        System.out.print("Enter User ID: ");
                        int issueUserId = sc.nextInt();

                        service.issueBook(issueBookId, issueUserId);
                        break;

                    case 4:
                        System.out.print("Enter Book ID to Return: ");
                        int returnBookId = sc.nextInt();

                        service.returnBook(returnBookId);
                        break;

                    case 5:
                        System.out.print("Enter Title Keyword: ");
                        String searchTitle = sc.nextLine();

                        service.searchByTitle(searchTitle);
                        break;

                    case 6:
                        System.out.print("Enter Author Keyword: ");
                        String searchAuthor = sc.nextLine();

                        service.searchByAuthor(searchAuthor);
                        break;

                    case 7:
                        System.out.println("Exiting...");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (SQLException e) {
                System.out.println("Database Error: " + e.getMessage());
            }
        }
    }
}