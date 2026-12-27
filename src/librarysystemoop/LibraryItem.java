package librarysystemoop;
/*
 * Abstract parent class for all library items.
 * Book and Magazine will inherit from this class.
 */
public abstract class LibraryItem {

    // Private attributes (Encapsulation)
    private int id;
    private String title;
    private boolean available;

    // Constructor 1
    public LibraryItem(int id, String title) {
        this.id = id;
        this.title = title;
        this.available = true;
    }

    // Constructor 2 (Overloading)
    public LibraryItem(int id, String title, boolean available) {
        this.id = id;
        this.title = title;
        this.available = available;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    // Abstract methods
    public abstract void displayInfo();

    public abstract String getType();

    // Override toString method
    @Override
    public String toString() {
        return "ID: " + id
                + "\nTitle: " + title
                + "\nAvailable: " + available;
    }
}
