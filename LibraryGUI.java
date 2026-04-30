import javax.swing.*;
import java.awt.*;
import java.util.List;

public class LibraryGUI extends JFrame {
    private LibraryService library;

    public LibraryGUI(LibraryService library) {
        this.library = library;
        setTitle("Library Management System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(0, 2)); // 2 columns of buttons

        initUI();
    }

    private void initUI() {
        JButton addBookBtn = new JButton("Add Book");
        JButton viewBooksBtn = new JButton("View Books");
        JButton addMemberBtn = new JButton("Add Member");
        JButton viewMembersBtn = new JButton("View Members");
        JButton borrowBookBtn = new JButton("Borrow Book");
        JButton returnBookBtn = new JButton("Return Book");
        JButton resetBtn = new JButton("Reset");
        JButton exitBtn = new JButton("Exit");

        add(addBookBtn);
        add(viewBooksBtn);
        add(addMemberBtn);
        add(viewMembersBtn);
        add(borrowBookBtn);
        add(returnBookBtn);
        add(resetBtn);
        add(exitBtn);

        // Actions
        addBookBtn.addActionListener(e -> {
            String bookId = JOptionPane.showInputDialog("Enter Book ID:");
            String title = JOptionPane.showInputDialog("Enter Title:");
            String author = JOptionPane.showInputDialog("Enter Author:");

            if (bookId != null && !bookId.trim().isEmpty() &&
                title != null && !title.trim().isEmpty() &&
                author != null && !author.trim().isEmpty()) {

                library.addBook(new Book(bookId.trim(), title.trim(), author.trim()));
                FileHandler.saveBooks(library.getBooks());
                JOptionPane.showMessageDialog(this, "Book added!");
            } else {
                JOptionPane.showMessageDialog(this, "Invalid input. Book not added.");
            }
        });

        viewBooksBtn.addActionListener(e -> {
            StringBuilder sb = new StringBuilder("Books:\n");
            for (Book b : library.getBooks()) sb.append(b).append("\n");
            JOptionPane.showMessageDialog(this, sb.toString());
        });

        addMemberBtn.addActionListener(e -> {
            String memberId = JOptionPane.showInputDialog("Enter Member ID:");
            String name = JOptionPane.showInputDialog("Enter Name:");

            if (memberId != null && !memberId.trim().isEmpty() &&
                name != null && !name.trim().isEmpty()) {

                library.addMember(new Member(memberId.trim(), name.trim()));
                FileHandler.saveMembers(library.getMembers());
                JOptionPane.showMessageDialog(this, "Member added!");
            } else {
                JOptionPane.showMessageDialog(this, "Invalid input. Member not added.");
            }
        });

        viewMembersBtn.addActionListener(e -> {
            StringBuilder sb = new StringBuilder("Members:\n");
            for (Member m : library.getMembers()) sb.append(m).append("\n");
            JOptionPane.showMessageDialog(this, sb.toString());
        });

        borrowBookBtn.addActionListener(e -> {
            String memberId = JOptionPane.showInputDialog("Enter Member ID:");
            String bookId = JOptionPane.showInputDialog("Enter Book ID:");
            if (memberId != null && !memberId.trim().isEmpty() &&
                bookId != null && !bookId.trim().isEmpty()) {
                if (library.borrowBook(memberId.trim(), bookId.trim())) {
                    FileHandler.saveMembers(library.getMembers());
                    JOptionPane.showMessageDialog(this, "Book borrowed!");
                } else {
                    JOptionPane.showMessageDialog(this, "Borrow failed.");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Invalid input. Borrow failed.");
            }
        });

        returnBookBtn.addActionListener(e -> {
            String memberId = JOptionPane.showInputDialog("Enter Member ID:");
            String bookId = JOptionPane.showInputDialog("Enter Book ID:");
            if (memberId != null && !memberId.trim().isEmpty() &&
                bookId != null && !bookId.trim().isEmpty()) {
                if (library.returnBook(memberId.trim(), bookId.trim())) {
                    FileHandler.saveMembers(library.getMembers());
                    JOptionPane.showMessageDialog(this, "Book returned!");
                } else {
                    JOptionPane.showMessageDialog(this, "Return failed.");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Invalid input. Return failed.");
            }
        });

        resetBtn.addActionListener(e -> {
            FileHandler.saveBooks(new java.util.ArrayList<>());
            FileHandler.saveMembers(new java.util.ArrayList<>());
            library = new LibraryService(new java.util.ArrayList<>(), new java.util.ArrayList<>());
            JOptionPane.showMessageDialog(this, "Library reset!");
        });

        exitBtn.addActionListener(e -> System.exit(0));
    }

    public static void main(String[] args) {
        List<Book> books = FileHandler.loadBooks();
        List<Member> members = FileHandler.loadMembers();
        LibraryService library = new LibraryService(books, members);

        SwingUtilities.invokeLater(() -> new LibraryGUI(library).setVisible(true));
    }
}
