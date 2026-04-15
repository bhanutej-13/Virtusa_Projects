package LibraryManagementSystem;

public class Book {

    private int bookId;
    private String bookTitle;
    private String author;
    private boolean issued;

    public Book(int bookId,String bookTitle,String author,boolean issued){
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.author = author;
        this.issued = issued;
    }

    public int getBookId(){
        return bookId;
    }

    public String getBookTitle(){
        return bookTitle;
    }

    public String getAuthor(){
        return author;
    }

    public boolean isIssued(){
        return issued;
    }

    public void setIssued(boolean issued){
        this.issued = issued;
    }
}