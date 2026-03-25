import java.util.*;

/**
 * Entry point for the Library Management System.
 */
public class Main {
    public static void main(String[] args) {
        List<Book> books = FileHandler.loadBooks();
        List<Member> members = FileHandler.loadMembers();

        LibraryService library = new LibraryService(books, members);
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Add Member");
            System.out.println("4. View Members");
            System.out.println("5. Borrow Book");
            System.out.println("6. Return Book");
            System.out.println("7. Exit");
            System.out.println("8. Reset");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    String bookId = sc.nextLine();
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    library.addBook(new Book(bookId, title, author));
                    FileHandler.saveBooks(library.getBooks());

                    break;

                case 2:
                    System.out.println("Books:");
                    for (Book b : library.getBooks()) System.out.println(b);
                    break;

                case 3:
                    System.out.print("Enter Member ID: ");
                    String memberId = sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    library.addMember(new Member(memberId, name));
                    FileHandler.saveMembers(library.getMembers());

                    break;

                case 4:
                    System.out.println("Members:");
                    for (Member m : library.getMembers()) System.out.println(m);
                    break;

                case 5:
                    System.out.print("Enter Member ID: ");
                    String borrowMemberId = sc.nextLine();
                    System.out.print("Enter Book ID: ");
                    String borrowBookId = sc.nextLine();
                    library.borrowBook(borrowMemberId, borrowBookId);
                    FileHandler.saveMembers(library.getMembers());
                    break;

                case 6:
                    System.out.print("Enter Member ID: ");
                    String returnMemberId = sc.nextLine();
                    System.out.print("Enter Book ID: ");
                    String returnBookId = sc.nextLine();
                    library.returnBook(returnMemberId, returnBookId);
                    FileHandler.saveMembers(library.getMembers());
                    break;

                case 7:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                case 8:
                    System.out.println("Resetting library...");
                    FileHandler.saveBooks(new ArrayList<>());   // overwrite with empty list
                    FileHandler.saveMembers(new ArrayList<>()); // overwrite with empty list
                    library = new LibraryService(new ArrayList<>(), new ArrayList<>());
                    break;
    
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
