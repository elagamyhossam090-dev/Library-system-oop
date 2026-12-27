package librarysystemoop;

//Magazine class inherits from LibraryItem.
public class Magazine extends LibraryItem {

    // Private attributes (Encapsulation)
    private int issueNumber;
    private String month;

    // Constructor 1
    public Magazine(int id, String title,
            int issueNumber, String month) {
        super(id, title);
        this.issueNumber = issueNumber;
        this.month = month;
    }

    // Constructor 2 (Overloading)
    public Magazine(int id, String title, int issueNumber,
            String month, boolean available) {
        super(id, title, available);
        this.issueNumber = issueNumber;
        this.month = month;
    }

    // Getters and Setters
    public int getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(int issueNumber) {
        this.issueNumber = issueNumber;
    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    // Override displayInfo method
    @Override
    public void displayInfo() {
        System.out.println("===== Magazine Information =====");
        System.out.println("ID: " + getId());
        System.out.println("Title: " + getTitle());
        System.out.println("Issue Number: " + issueNumber);
        System.out.println("Month: " + month);
        System.out.println("Available: " + isAvailable());
    }

    // Override getType method
    @Override
    public String getType() {
        return "Magazine";
    }
}
