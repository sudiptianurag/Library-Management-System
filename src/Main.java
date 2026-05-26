import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static LibraryService service = new LibraryService();

    public static void main(String[] args) {
        System.out.println("\n  ╔══════════════════════════════════════╗");
        System.out.println("  ║    LIBRARY MANAGEMENT SYSTEM         ║");
        System.out.println("  ║    Built with Java + JDBC + MySQL    ║");
        System.out.println("  ╚══════════════════════════════════════╝");

        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = getIntInput("  Enter choice: ");

            switch (choice) {
                case 1: bookMenu(); break;
                case 2: memberMenu(); break;
                case 3: issueReturnMenu(); break;
                case 4:
                    System.out.println("\n  Thank you for using Library Management System. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("\n  Invalid choice. Please try again.");
            }
        }
        sc.close();
    }

    // ─────────────────────────────────────────────
    //  MENUS
    // ─────────────────────────────────────────────

    static void printMainMenu() {
        System.out.println("\n  ┌──────────────────────────────┐");
        System.out.println("  │         MAIN MENU            │");
        System.out.println("  ├──────────────────────────────┤");
        System.out.println("  │  1. Manage Books             │");
        System.out.println("  │  2. Manage Members           │");
        System.out.println("  │  3. Issue / Return Books     │");
        System.out.println("  │  4. Exit                     │");
        System.out.println("  └──────────────────────────────┘");
    }

    static void bookMenu() {
        System.out.println("\n  ── BOOK MANAGEMENT ──");
        System.out.println("  1. Add Book");
        System.out.println("  2. View All Books");
        System.out.println("  3. Delete Book");
        System.out.println("  4. Back to Main Menu");

        int choice = getIntInput("  Enter choice: ");
        switch (choice) {
            case 1:
                System.out.print("  Enter Book Title  : "); String title = sc.nextLine();
                System.out.print("  Enter Author Name : "); String author = sc.nextLine();
                int qty = getIntInput("  Enter Quantity    : ");
                service.addBook(title, author, qty);
                break;
            case 2:
                service.viewAllBooks();
                break;
            case 3:
                service.viewAllBooks();
                int bookId = getIntInput("\n  Enter Book ID to delete: ");
                service.deleteBook(bookId);
                break;
            case 4:
                break;
            default:
                System.out.println("\n  Invalid choice.");
        }
    }

    static void memberMenu() {
        System.out.println("\n  ── MEMBER MANAGEMENT ──");
        System.out.println("  1. Register Member");
        System.out.println("  2. View All Members");
        System.out.println("  3. Back to Main Menu");

        int choice = getIntInput("  Enter choice: ");
        switch (choice) {
            case 1:
                System.out.print("  Enter Member Name  : "); String name = sc.nextLine();
                System.out.print("  Enter Member Email : "); String email = sc.nextLine();
                service.addMember(name, email);
                break;
            case 2:
                service.viewAllMembers();
                break;
            case 3:
                break;
            default:
                System.out.println("\n  Invalid choice.");
        }
    }

    static void issueReturnMenu() {
        System.out.println("\n  ── ISSUE / RETURN ──");
        System.out.println("  1. Issue Book to Member");
        System.out.println("  2. Return Book");
        System.out.println("  3. View All Issued Books");
        System.out.println("  4. Back to Main Menu");

        int choice = getIntInput("  Enter choice: ");
        switch (choice) {
            case 1:
                service.viewAllBooks();
                int bookId = getIntInput("\n  Enter Book ID to issue : ");
                service.viewAllMembers();
                int memberId = getIntInput("\n  Enter Member ID        : ");
                service.issueBook(bookId, memberId);
                break;
            case 2:
                service.viewIssuedBooks();
                int issuedId = getIntInput("\n  Enter Issued Record ID to return: ");
                service.returnBook(issuedId);
                break;
            case 3:
                service.viewIssuedBooks();
                break;
            case 4:
                break;
            default:
                System.out.println("\n  Invalid choice.");
        }
    }

    // ─────────────────────────────────────────────
    //  HELPER
    // ─────────────────────────────────────────────

    static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int val = Integer.parseInt(sc.nextLine().trim());
                return val;
            } catch (NumberFormatException e) {
                System.out.println("  Please enter a valid number.");
            }
        }
    }
}
