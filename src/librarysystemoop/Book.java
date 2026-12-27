package librarysystemoop;

//Book class inherits from LibraryItem.
public class Book extends LibraryItem {

    // Private attributes
    private String author;
    private String ISBN;
    private String category;

    // Constructor 1
    public Book(int id, String title, String author,
            String ISBN, String category) {

        super(id, title);

        this.author = author;
        this.ISBN = ISBN;
        this.category = category;
    }

    // Constructor 2 (Overloading)
    public Book(int id, String title, String author,
            String ISBN, String category, boolean available) {

        super(id, title, available);

        this.author = author;
        this.ISBN = ISBN;
        this.category = category;
    }

    // Getters and Setters
    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    // Override displayInfo method
    @Override
    public void displayInfo() {

        System.out.println("===== Book Information =====");
        System.out.println("ID: " + getId());
        System.out.println("Title: " + getTitle());
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + ISBN);
        System.out.println("Category: " + category);
        System.out.println("Available: " + isAvailable());
    }

    // Override getType method
    @Override
    public String getType() {
        return "Book";
    }
}
