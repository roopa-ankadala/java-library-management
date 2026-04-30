import java.io.Serializable;

public class Book implements Serializable {
    private String bookId;
    private String title;
    private String author;
    private boolean isBorrowed;  // NEW field

    public Book(String bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isBorrowed = false; // default: not borrowed
    }

    public String getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }

    // ✅ These are the methods your Member class calls
    public boolean isBorrowed() { 
        return isBorrowed; 
    }

    public void setBorrowed(boolean borrowed) { 
        this.isBorrowed = borrowed; 
    }

    @Override
    public String toString() {
        return bookId + " - " + title + " by " + author + (isBorrowed ? " [Borrowed]" : " [Available]");
    }
}
