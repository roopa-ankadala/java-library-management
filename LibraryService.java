
import java.util.List;

public class LibraryService {
    private List<Book> books;
    private List<Member> members;

    public LibraryService(List<Book> books, List<Member> members) {
        this.books = books;
        this.members = members;
    }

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
    public List<Book> getBooks() { return books; }
    public List<Member> getMembers() { return members; }

    public Book findBookById(String bookId) {
        for (Book b : books) if (b.getBookId().equals(bookId)) return b;
        return null;
    }

    public Member findMemberById(String memberId) {
        for (Member m : members) if (m.getMemberId().equals(memberId)) return m;
        return null;
    }

    public boolean borrowBook(String memberId, String bookId) {
        Member member = findMemberById(memberId);
        Book book = findBookById(bookId);
        if (member == null || book == null) return false;
        return member.borrowBook(book);
    }

    public boolean returnBook(String memberId, String bookId) {
        Member member = findMemberById(memberId);
        Book book = findBookById(bookId);
        if (member == null || book == null) return false;
        return member.returnBook(book);
    }
}
