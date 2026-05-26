import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LibraryService {

    //  BOOK OPERATIONS

    public void addBook(String title, String author, int quantity) {
        String query = "INSERT INTO books (title, author, quantity) VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, title);
            ps.setString(2, author);
            ps.setInt(3, quantity);
            ps.executeUpdate();
            System.out.println("\n  Book \"" + title + "\" added successfully!");

        } catch (SQLException e) {
            System.out.println("\n  Error adding book: " + e.getMessage());
        }
    }

    public void viewAllBooks() {
        String query = "SELECT * FROM books";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            System.out.println("\n  +------+--------------------------------+----------------------+----------+");
            System.out.println("  | ID   | Title                          | Author               | Quantity |");
            System.out.println("  +------+--------------------------------+----------------------+----------+");

            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                Book book = new Book(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getInt("quantity")
                );
                System.out.println("  " + book);
            }

            if (!hasData) System.out.println("  | No books found in the library.                                        |");
            System.out.println("  +------+--------------------------------+----------------------+----------+");

        } catch (SQLException e) {
            System.out.println("\n  Error fetching books: " + e.getMessage());
        }
    }

    public void deleteBook(int bookId) {
        String query = "DELETE FROM books WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, bookId);
            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("\n  Book with ID " + bookId + " deleted successfully!");
            else
                System.out.println("\n  No book found with ID: " + bookId);

        } catch (SQLException e) {
            System.out.println("\n  Error deleting book: " + e.getMessage());
        }
    }

    // ─────────────────────────────────────────────
    //  MEMBER OPERATIONS
    // ─────────────────────────────────────────────

    public void addMember(String name, String email) {
        String query = "INSERT INTO members (name, email) VALUES (?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.executeUpdate();
            System.out.println("\n  Member \"" + name + "\" registered successfully!");

        } catch (SQLException e) {
            System.out.println("\n  Error adding member: " + e.getMessage());
        }
    }

    public void viewAllMembers() {
        String query = "SELECT * FROM members";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            System.out.println("\n  +------+---------------------------+--------------------------------+");
            System.out.println("  | ID   | Name                      | Email                          |");
            System.out.println("  +------+---------------------------+--------------------------------+");

            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                Member m = new Member(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email")
                );
                System.out.println("  " + m);
            }

            if (!hasData) System.out.println("  | No members registered yet.                                        |");
            System.out.println("  +------+---------------------------+--------------------------------+");

        } catch (SQLException e) {
            System.out.println("\n  Error fetching members: " + e.getMessage());
        }
    }

    // ─────────────────────────────────────────────
    //  ISSUE / RETURN OPERATIONS
    // ─────────────────────────────────────────────

    public void issueBook(int bookId, int memberId) {
        try (Connection con = DBConnection.getConnection()) {

            // Check if book is available
            PreparedStatement check = con.prepareStatement("SELECT quantity FROM books WHERE id = ?");
            check.setInt(1, bookId);
            ResultSet rs = check.executeQuery();

            if (!rs.next()) {
                System.out.println("\n  No book found with ID: " + bookId);
                return;
            }

            int qty = rs.getInt("quantity");
            if (qty <= 0) {
                System.out.println("\n  Sorry, this book is currently out of stock!");
                return;
            }

            // Issue the book
            PreparedStatement issue = con.prepareStatement(
                "INSERT INTO issued_books (book_id, member_id, issue_date) VALUES (?, ?, CURDATE())"
            );
            issue.setInt(1, bookId);
            issue.setInt(2, memberId);
            issue.executeUpdate();

            // Reduce quantity
            PreparedStatement update = con.prepareStatement(
                "UPDATE books SET quantity = quantity - 1 WHERE id = ?"
            );
            update.setInt(1, bookId);
            update.executeUpdate();

            System.out.println("\n  Book issued successfully to Member ID: " + memberId);

        } catch (SQLException e) {
            System.out.println("\n  Error issuing book: " + e.getMessage());
        }
    }

    public void returnBook(int issuedId) {
        try (Connection con = DBConnection.getConnection()) {

            // Get the book_id from issued record
            PreparedStatement fetch = con.prepareStatement(
                "SELECT book_id, return_date FROM issued_books WHERE id = ?"
            );
            fetch.setInt(1, issuedId);
            ResultSet rs = fetch.executeQuery();

            if (!rs.next()) {
                System.out.println("\n  No issued record found with ID: " + issuedId);
                return;
            }

            if (rs.getDate("return_date") != null) {
                System.out.println("\n  This book has already been returned!");
                return;
            }

            int bookId = rs.getInt("book_id");

            // Mark return date
            PreparedStatement ret = con.prepareStatement(
                "UPDATE issued_books SET return_date = CURDATE() WHERE id = ?"
            );
            ret.setInt(1, issuedId);
            ret.executeUpdate();

            // Increase quantity
            PreparedStatement update = con.prepareStatement(
                "UPDATE books SET quantity = quantity + 1 WHERE id = ?"
            );
            update.setInt(1, bookId);
            update.executeUpdate();

            System.out.println("\n  Book returned successfully! Record ID: " + issuedId);

        } catch (SQLException e) {
            System.out.println("\n  Error returning book: " + e.getMessage());
        }
    }

    public void viewIssuedBooks() {
        String query =
            "SELECT ib.id, b.title, m.name, ib.issue_date, ib.return_date " +
            "FROM issued_books ib " +
            "JOIN books b ON ib.book_id = b.id " +
            "JOIN members m ON ib.member_id = m.id";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            System.out.println("\n  +------+----------------------+------------------+------------+-------------+");
            System.out.println("  | ID   | Book Title           | Member Name      | Issue Date | Return Date |");
            System.out.println("  +------+----------------------+------------------+------------+-------------+");

            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                String returnDate = rs.getDate("return_date") != null
                    ? rs.getDate("return_date").toString()
                    : "Not returned";
                System.out.printf("  | %-4d | %-20s | %-16s | %-10s | %-11s |%n",
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("name"),
                    rs.getDate("issue_date"),
                    returnDate
                );
            }

            if (!hasData) System.out.println("  | No books have been issued yet.                                               |");
            System.out.println("  +------+----------------------+------------------+------------+-------------+");

        } catch (SQLException e) {
            System.out.println("\n  Error fetching issued books: " + e.getMessage());
        }
    }
}
