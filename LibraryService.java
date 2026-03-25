import java.util.ArrayList;
import java.util.List;

/**
 * Provides operations for managing books and members in the library.
 */
public class LibraryService {
    private List<Book> books;
    private List<Member> members;
    public LibraryService(List<Book> books, List<Member> members) {
    this.books = books;
    this.members = members;
    }

    // Book operations
    public boolean addBook(Book book) {
        for (Book b : books) {
            if (b.getBookId().equals(book.getBookId())) {
                System.out.println("Duplicate Book ID. Cannot add.");
                return false;
            }
        }
        books.add(book);
        return true;
    }

    public List<Book> getBooks() { return books; }

    // Member operations
    public boolean addMember(Member member) {
        for (Member m : members) {
            if (m.getMemberId().equals(member.getMemberId())) {
                System.out.println("Duplicate Member ID. Cannot add.");
                return false;
            }
        }
        members.add(member);
        return true;
    }

    public List<Member> getMembers() { return members; }

    public Member findMemberById(String id) {
        for (Member m : members) {
            if (m.getMemberId().equals(id)) return m;
        }
        return null;
    }

    public Book findBookById(String id) {
        for (Book b : books) {
            if (b.getBookId().equals(id)) return b;
        }
        return null;
    }

    public boolean borrowBook(String memberId, String bookId) {
        Member member = findMemberById(memberId);
        Book book = findBookById(bookId);
        if (member == null || book == null) {
            System.out.println("Invalid Member ID or Book ID.");
            return false;
        }
        member.borrowBook(book);
        return true;
    }

    public boolean returnBook(String memberId, String bookId) {
        Member member = findMemberById(memberId);
        Book book = findBookById(bookId);
        if (member == null || book == null) {
            System.out.println("Invalid Member ID or Book ID.");
            return false;
        }
        member.returnBook(book);
        return true;
    }
}
