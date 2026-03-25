import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a library member with an ID, name, and borrowed books.
 */
public class Member implements Serializable {
    private String memberId;
    private String name;
    private List<Book> borrowedBooks;

    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
    }

    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public List<Book> getBorrowedBooks() { return borrowedBooks; }

    public void borrowBook(Book book) {
        borrowedBooks.add(book);
    }

    public void returnBook(Book book) {
        borrowedBooks.remove(book);
    }

    @Override
    public String toString() {
        return memberId + " - " + name + " (Borrowed: " + borrowedBooks.size() + ")";
    }
}
