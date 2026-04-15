package LibraryManagementSystem;

import java.time.LocalDate;

public class Transaction {

    private int transactionId;
    private int bookId;
    private int userId;
    private LocalDate issueDate;
    private LocalDate dueDate;

    public Transaction(int transactionId,int bookId,int userId,LocalDate issueDate,LocalDate dueDate){
        this.transactionId = transactionId;
        this.bookId = bookId;
        this.userId = userId;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
    }

    public int getTransactionId(){
        return transactionId;
    }

    public int getBookId(){
        return bookId;
    }

    public int getUserId(){
        return userId;
    }

    public LocalDate getIssueDate(){
        return issueDate;
    }

    public LocalDate getDueDate(){
        return dueDate;
    }
}