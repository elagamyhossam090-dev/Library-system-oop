
package librarysystemoop;

public class Loan {

    private int loanId;
    private Member member;
    private LibraryItem item;
    private String borrowDate;
    private String returnDate;
    private boolean returned;

    // constructor of loan
    public Loan(int loanId, Member member, LibraryItem item,
            String borrowDate, String returnDate) {
        this.loanId = loanId;
        this.member = member;
        this.item = item;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
        this.returned = false;
    }

    // getters
    public int getLoanId() {
        return loanId;
    }

    public Member getMember() {
        return member;
    }

    public LibraryItem getItem() {
        return item;
    }

    public String getBorrowDate() {
        return borrowDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    // getter and setter for returned
    public boolean isReturned() {
        return returned;
    }

    public void setReturned(boolean returned) {
        this.returned = returned;
    }

    // display Loan Info
    public void displayLoanInfo() {
        System.out.println("Loan ID: " + loanId);
        System.out.println("Member: " + member.getName());
        System.out.println("Item: " + item.getTitle());
        System.out.println("Borrow Date: " + borrowDate);
        System.out.println("Return Date: " + returnDate);
        System.out.println("Returned: " + returned);
    }
}
