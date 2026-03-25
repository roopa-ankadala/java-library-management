import java.io.Serializable;

/**
 * Represents a book in the library.
 */
public class Book implements Serializable {
    private String bookId;
    private String title;
    private String author;

    public Book(String bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
    }

    public String getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }

    @Override
    public String toString() {
        return bookId + " - " + title + " by " + author;
    }
}
