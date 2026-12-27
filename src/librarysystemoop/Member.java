package librarysystemoop;

//Member class inherits from Person class
public class Member extends Person {

    private int memberid;
    private int maxBooks;

    // conctructor
    public Member(int i, String n, String p, int memberid, int maxBooks) {
        super(i, n, p);
        this.memberid = memberid;
        this.maxBooks = maxBooks;
    }

    //setter
    public void setMemberid(int memberid) {
        this.memberid = memberid;
    }

    public void setMaxBooks(int maxBooks) {
        this.maxBooks = maxBooks;
    }

    //getter
    public int getMemberid() {
        return memberid;
    }

    public int getMaxBooks() {
        return maxBooks;
    }

    @Override
    public String getDetails() {
        return " ID: " + getId() + " Name: " + getName() + " Phone: " + getPhone() + " Member id: " + getMemberid()
                + " Max Books: " + getMaxBooks();
    }

}
