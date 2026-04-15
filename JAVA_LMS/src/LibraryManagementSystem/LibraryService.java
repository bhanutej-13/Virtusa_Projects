package LibraryManagementSystem;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class LibraryService {

    private BookDAO bookDAO = new BookDAO();
    private UserDAO userDAO = new UserDAO();
    private TransactionDAO transactionDAO = new TransactionDAO();

    public void addBook(Book book) throws SQLException {
        if (bookDAO.getBookById(book.getBookId()) != null) {
            System.out.println("Book ID already exists.");
            return;
        }

        bookDAO.addBook(book);
        System.out.println("Book added successfully.");
    }

    public void registerUser(User user) throws SQLException {
        if (userDAO.getUserById(user.getUserId()) != null) {
            System.out.println("User ID already exists.");
            return;
        }

        userDAO.addUser(user);
        System.out.println("User registered successfully.");
    }

    public void issueBook(int bookId, int userId) throws SQLException {
        Book book = bookDAO.getBookById(bookId);
        User user = userDAO.getUserById(userId);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        if (book.isIssued()) {
            System.out.println("Book already issued.");
            return;
        }

        transactionDAO.createTransaction(bookId, userId);
        bookDAO.updateIssuedStatus(bookId, true);

        System.out.println("Book issued successfully.");
    }

    public void returnBook(int bookId) throws SQLException {
        LocalDate dueDate = transactionDAO.getDueDate(bookId);

        if (dueDate == null) {
            System.out.println("No active transaction found.");
            return;
        }

        long lateDays = ChronoUnit.DAYS.between(dueDate, LocalDate.now());

        if (lateDays > 0) {
            System.out.println("Late return fine: ₹" + (lateDays * 5));
        } else {
            System.out.println("Returned on time.");
        }

        transactionDAO.deleteTransaction(bookId);
        bookDAO.updateIssuedStatus(bookId, false);

        System.out.println("Book returned successfully.");
    }

    public void searchByTitle(String title) throws SQLException {
        List<Book> books = bookDAO.searchByTitle(title);

        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }

        for (Book book : books) {
            System.out.println(book.getBookId() + " | " +
                    book.getBookTitle() + " | " +
                    book.getAuthor());
        }
    }

    public void searchByAuthor(String author) throws SQLException {
        List<Book> books = bookDAO.searchByAuthor(author);

        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }

        for (Book book : books) {
            System.out.println(book.getBookId() + " | " +
                    book.getBookTitle() + " | " +
                    book.getAuthor());
        }
    }
}