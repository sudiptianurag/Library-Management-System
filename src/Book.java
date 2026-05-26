public class Book {

    private int id;
    private String title;
    private String author;
    private int quantity;

    // Constructor
    public Book(int id, String title, String author, int quantity) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.quantity = quantity;
    }

    // Getters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getQuantity() { return quantity; }

    @Override
    public String toString() {
        return String.format("| %-4d | %-30s | %-20s | %-8d |", id, title, author, quantity);
    }
}
