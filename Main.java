import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Book> books = FileHandler.loadBooks();
        List<Member> members = FileHandler.loadMembers();
        LibraryService library = new LibraryService(books, members);

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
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
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    String bookId = scanner.nextLine().trim();
                    System.out.print("Enter Title: ");
                    String title = scanner.nextLine().trim();
                    System.out.print("Enter Author: ");
                    String author = scanner.nextLine().trim();

                    if (!bookId.isEmpty() && !title.isEmpty() && !author.isEmpty()) {
                        library.addBook(new Book(bookId, title, author));
                        FileHandler.saveBooks(library.getBooks());
                        System.out.println("Book added successfully!");
                    } else {
                        System.out.println("Invalid input. Book not added.");
                    }
                    break;

                case 2:
                    System.out.println("Books:");
                    for (Book b : library.getBooks()) {
                        if (b.getBookId() != null && b.getTitle() != null && b.getAuthor() != null) {
                            System.out.println(b);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Member ID: ");
                    String memberId = scanner.nextLine().trim();
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine().trim();

                    if (!memberId.isEmpty() && !name.isEmpty()) {
                        library.addMember(new Member(memberId, name));
                        FileHandler.saveMembers(library.getMembers());
                        System.out.println("Member added successfully!");
                    } else {
                        System.out.println("Invalid input. Member not added.");
                    }
                    break;

                case 4:
                    System.out.println("Members:");
                    for (Member m : library.getMembers()) {
                        if (m.getMemberId() != null && m.getName() != null) {
                            System.out.println(m);
                        }
                    }
                    break;

                case 5:
                    System.out.print("Enter Member ID: ");
                    String borrowMemberId = scanner.nextLine().trim();
                    System.out.print("Enter Book ID: ");
                    String borrowBookId = scanner.nextLine().trim();
                    if (library.borrowBook(borrowMemberId, borrowBookId)) {
                        FileHandler.saveMembers(library.getMembers());
                        System.out.println("Book borrowed successfully!");
                    } else {
                        System.out.println("Borrow failed.");
                    }
                    break;

                case 6:
                    System.out.print("Enter Member ID: ");
                    String returnMemberId = scanner.nextLine().trim();
                    System.out.print("Enter Book ID: ");
                    String returnBookId = scanner.nextLine().trim();
                    if (library.returnBook(returnMemberId, returnBookId)) {
                        FileHandler.saveMembers(library.getMembers());
                        System.out.println("Book returned successfully!");
                    } else {
                        System.out.println("Return failed.");
                    }
                    break;

                case 7:
                    System.out.println("Exiting...");
                    break;

                case 8:
                    FileHandler.saveBooks(new java.util.ArrayList<>());
                    FileHandler.saveMembers(new java.util.ArrayList<>());
                    library = new LibraryService(new java.util.ArrayList<>(), new java.util.ArrayList<>());
                    System.out.println("Library reset!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 7);

        scanner.close();
    }
}
