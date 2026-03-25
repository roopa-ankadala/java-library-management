import java.io.*;
import java.util.*;

/**
 * Handles saving and loading of data to files.
 */
public class FileHandler {
    public static void saveBooks(List<Book> books) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("books.dat"))) {
            out.writeObject(books);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

// Load
    @SuppressWarnings("unchecked")
    public static List<Book> loadBooks() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("books.dat"))) {
            return (List<Book>) in.readObject();
        } catch (Exception e) {
            return new ArrayList<>(); // start fresh if file not found
        }
    }
// Save Members
    public static void saveMembers(List<Member> members) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("members.dat"))) {
            out.writeObject(members);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

// Load Members
    @SuppressWarnings("unchecked")
    public static List<Member> loadMembers() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("members.dat"))) {
            return (List<Member>) in.readObject();
        } catch (Exception e) {
            return new ArrayList<>(); // start fresh if file not found
        }
    }
}

