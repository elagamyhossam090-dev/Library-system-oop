package librarysystemoop;

import java.util.ArrayList;


public class Library {

    // Library data
    private String name;
    private ArrayList<LibraryItem> items;
    private ArrayList<Member> members;
    private ArrayList<Loan> loans;

    // Constructor
    public Library(String name) {
        this.name = name;
        items = new ArrayList<LibraryItem>();
        members = new ArrayList<Member>();
        loans = new ArrayList<Loan>();
    }

    // Get library name
    public String getName() {
        return name;
    }

    // Set library name
    public void setName(String name) {
        this.name = name;
    }

    // Get all library items
    public ArrayList<LibraryItem> getItems() {
        return items;
    }

    // Get all members
    public ArrayList<Member> getMembers() {
        return members;
    }

    // Get all loans
    public ArrayList<Loan> getLoans() {
        return loans;
    }

    // Add one item
    public void addItem(LibraryItem item) {
        items.add(item);
    }

    // Add multiple items
    public void addItem(ArrayList<LibraryItem> newItems) {
        for (int i = 0; i < newItems.size(); i++) {
            items.add(newItems.get(i));
        }
    }

    // Add a member
    public void addMember(Member member) {
        members.add(member);
    }

    // Remove an item using its ID
    public void removeItem(int id) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getId() == id) {

                // Check if the item has an active loan
                for (int j = 0; j < loans.size(); j++) {
                    if (loans.get(j).getItem().getId() == id
                            && !loans.get(j).isReturned()) {
                        System.out.println("Cannot remove an item that is currently borrowed.");
                        return;
                    }
                }

                items.remove(i);
                System.out.println("Item removed.");
                return;
            }
        }

        System.out.println("Item not found.");
    }

    // Display all items
    public void displayAllItems() {
        for (int i = 0; i < items.size(); i++) {
            items.get(i).displayInfo();
        }
    }

    // Search for an item using its ID
    public LibraryItem searchItem(int id) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getId() == id) {
                return items.get(i);
            }
        }

        return null;
    }

    // Sort items alphabetically by title
    public void sortItems() {
        for (int i = 0; i < items.size(); i++) {
            for (int j = i + 1; j < items.size(); j++) {
                if (items.get(i).getTitle().compareTo(items.get(j).getTitle()) > 0) {
                    LibraryItem temp = items.get(i);
                    items.set(i, items.get(j));
                    items.set(j, temp);
                }
            }
        }

        System.out.println("Items sorted.");
    }

    // Display all members
    public void displayMembers() {
        for (int i = 0; i < members.size(); i++) {
            System.out.println(members.get(i).getName());
        }
    }

    // Borrow an item
    public void borrowItem(int loanId, int memberId, int itemId,
            String borrowDate, String returnDate) {
        // Check if loan ID already exists
        for (int i = 0; i < loans.size(); i++) {
            if (loans.get(i).getLoanId() == loanId) {
                System.out.println("Loan ID already exists. Please use a different ID.");
                return;
            }
        }

        // Search for the member
        Member member = null;

        for (int i = 0; i < members.size(); i++) {
            if (members.get(i).getMemberid() == memberId) {
                member = members.get(i);
                break;
            }
        }

        // Check if the member exists
        if (member == null) {
            System.out.println("Member not found.");
            return;
        }

        // Search for the item
        LibraryItem item = searchItem(itemId);

        // Check if the item exists
        if (item == null) {
            System.out.println("Item not found.");
            return;
        }

        // Check if the item is available
        if (!item.isAvailable()) {
            System.out.println("Item is not available.");
            return;
        }

        // Count the member's active loans
        int activeLoans = 0;

        for (int i = 0; i < loans.size(); i++) {
            if (loans.get(i).getMember().getMemberid() == memberId
                    && !loans.get(i).isReturned()) {
                activeLoans++;
            }
        }

        // Check the maximum number of books
        if (activeLoans >= member.getMaxBooks()) {
            System.out.println("Member has reached the maximum borrowing limit.");
            return;
        }

        // Create a new loan
        Loan loan = new Loan(loanId, member, item, borrowDate, returnDate);

        // Add the loan to the library
        loans.add(loan);

        // Update item availability
        item.setAvailable(false);

        System.out.println("Item borrowed successfully.");
    }

    // Return an item using its loan ID
    public void returnItem(int loanId) {

        // Search for the loan
        for (int i = 0; i < loans.size(); i++) {
            if (loans.get(i).getLoanId() == loanId) {

                // Check if the item was already returned
                if (loans.get(i).isReturned()) {
                    System.out.println("This item has already been returned.");
                    return;
                }

                // Update loan status
                loans.get(i).setReturned(true);

                // Make the item available again
                loans.get(i).getItem().setAvailable(true);

                System.out.println("Item returned successfully.");
                return;
            }
        }

        System.out.println("Loan not found.");

    }

    // Display all loans
    public void displayLoans() {
        
        //If there is no loans in current 
        if (loans.isEmpty()) {
            System.out.println("No loans found._.");
            return;
        }
        
        //If there is
        for (int i = 0; i < loans.size(); i++) {
            loans.get(i).displayLoanInfo();
            System.out.println("----------------------");
        }
    }
}
