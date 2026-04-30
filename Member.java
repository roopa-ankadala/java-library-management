import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Member implements Serializable {
    private static final int MAX_BORROW_LIMIT = 3; // Borrow limit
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

    public boolean borrowBook(Book book) {
        if (borrowedBooks.size() >= MAX_BORROW_LIMIT) {
            System.out.println("Borrow limit reached! Cannot borrow more than " + MAX_BORROW_LIMIT + " books.");
            return false;
        }
        if (book.isBorrowed()) {   // ✅ call on the object
            System.out.println("Book already borrowed by someone else.");
            return false;
        }
        borrowedBooks.add(book);
        book.setBorrowed(true);    // ✅ call on the object
        return true;
    }

    public boolean returnBook(Book book) {
        if (borrowedBooks.remove(book)) {
            book.setBorrowed(false);   // ✅ call on the object
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return memberId + " - " + name + " (Borrowed: " + borrowedBooks.size() + ")";
    }
}
