
package librarysystemoop;

import java.util.ArrayList; // used to store dynamic lists of items, members, and loans
import java.util.Scanner; // used to take user input from the console
import java.time.LocalDate; // used to represent and compare borrow and return dates
import java.time.format.DateTimeFormatter; // used to set the (dd-MM-yyyy) date format
import java.time.format.DateTimeParseException; // used to catch errors when the user enters a wrong date format


public class _MshLibrarySystemOOPmain {
    public static void main(String[] args) {
                Scanner input = new Scanner(System.in);

        // create the library and librarian
        Library lib = new Library("The Library");
        Librarian librarian = new Librarian(011, "Sample Librarian", "01000000000", "EMP01");

        // add some books and magazines to test the program
        Book b1 = new Book(101, "Risalat al-Ghufran", " Abu al-'Ala' al-Ma'arri", "978-0132350343", "Literary Criticism");
        Book b2 = new Book(102, "Yotobia", "Ahmed Khaled Tawfeek", "978-7567890884", "Dark Fantasy"); 
        Book b3 = new Book(103, "King Lear", "William Shakespeare", "978-8877674774", "Tragedy");
        Book b4 = new Book(104, "Divine Comedy", "Dante  Alighieri", "978-9882334212", "Classical Comedy");

        Magazine m1 = new Magazine(201, "Daily Bugle", 12, "May");
        Magazine m2 = new Magazine(202, "National Geographic", 45, "June");

        // add books to the library
        ArrayList<LibraryItem> booksList = new ArrayList<>();
        booksList.add(b1);
        booksList.add(b2);
        booksList.add(b3);
        booksList.add(b4);
        lib.addItem(booksList);

        // add magazines to the library
        ArrayList<LibraryItem> magazinesList = new ArrayList<>();
        magazinesList.add(m1);
        magazinesList.add(m2);
        lib.addItem(magazinesList);

        // add some members
        Member mem1 = new Member(5001, "Member One", "01000000001", 1001, 2);
        Member mem2 = new Member(5002, "Member Two", "01000000002", 1002, 1);
        Member mem3 = new Member(5003, "Member Three", "01000000003", 1003, 3);
        lib.addMember(mem1);
        lib.addMember(mem2);
        lib.addMember(mem3);

        System.out.println("Welcome to " + lib.getName());
        System.out.println(librarian.getDetails());

        int choice = -1;

        // loop for the main menu
        while (choice != 0) {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1 . Add Book");
            System.out.println("2 . Add Magazine");
            System.out.println("3 . Add Member");
            System.out.println("4 . Show All Items");
            System.out.println("5 . Search Item by ID");
            System.out.println("6 . Sort Items by Title");
            System.out.println("7 . Remove Item");
            System.out.println("8 . Borrow Item");
            System.out.println("9 . Return Item");
            System.out.println("10. Show All Members");
            System.out.println("11. Show All Loans");
            System.out.println("0 . Exit?");
            System.out.print("Enter choice number: ");

            choice = input.nextInt();
            input.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    // get book details from user
                    System.out.print("Enter book id: ");
                    int id = input.nextInt();
                    input.nextLine();
                    System.out.print("Enter title: ");
                    String title = input.nextLine();
                    System.out.print("Enter author: ");
                    String author = input.nextLine();
                    System.out.print("Enter ISBN: ");
                    String isbn = input.nextLine();
                    System.out.print("Enter category: ");
                    String cat = input.nextLine();

                    Book newBook = new Book(id, title, author, isbn, cat);
                    lib.addItem(newBook);
                    System.out.println("Book added.");
                    break;

                case 2:
                    // get magazine details from user
                    System.out.print("Enter magazine id: ");
                    int magId = input.nextInt();
                    input.nextLine();
                    System.out.print("Enter title: ");
                    String magTitle = input.nextLine();
                    System.out.print("Enter issue number: ");
                    int issue = input.nextInt();
                    input.nextLine();
                    System.out.print("Enter month: ");
                    String month = input.nextLine();

                    Magazine newMag = new Magazine(magId, magTitle, issue, month);
                    lib.addItem(newMag);
                    System.out.println("Magazine added.");
                    break;

                case 3:
                    // get member details from user
                    System.out.print("Enter person id: ");
                    int personId = input.nextInt();
                    input.nextLine();
                    System.out.print("Enter name: ");
                    String name = input.nextLine();
                    System.out.print("Enter phone: ");
                    String phone = input.nextLine();
                    System.out.print("Enter member id: ");
                    int memId = input.nextInt();
                    System.out.print("Enter max books: ");
                    int max = input.nextInt();
                    input.nextLine();

                    Member newMember = new Member(personId, name, phone, memId, max);
                    lib.addMember(newMember);
                    System.out.println("Member added.");
                    break;

                case 4:
                    // display all books and magazines
                    lib.displayAllItems();
                    break;

                case 5:
                    // search for item using id
                    System.out.print("Enter item id to search: ");
                    int searchId = input.nextInt();
                    input.nextLine();

                    LibraryItem item = lib.searchItem(searchId);
                    if (item != null) {
                        System.out.println("Type: " + item.getType());
                        item.displayInfo();
                    } else {
                        System.out.println("Item not found.");
                    }
                    break;

                case 6:
                    // sort items alphabetically
                    lib.sortItems();
                    lib.displayAllItems();
                    break;

                case 7:
                    // remove item using id
                    System.out.print("Enter item id to remove: ");
                    int removeId = input.nextInt();
                    input.nextLine();
                    lib.removeItem(removeId);
                    break;

                 case 8:
                    // borrow an item
                    int loanId = 0;
                    boolean validLoanId = false;

                    // keep asking until user enters a loan id that is not already used
                    while (!validLoanId) {
                        System.out.print("Enter loan id: ");
                        loanId = input.nextInt();

                        boolean exists = false;
                        ArrayList<Loan> existingLoans = lib.getLoans();
                        for (int i = 0; i < existingLoans.size(); i++) {
                            if (existingLoans.get(i).getLoanId() == loanId) {
                                exists = true;
                                break;
                            }
                        }

                        if (exists) {
                            System.out.println("Loan ID already exists on the system,\nEnter a different loan ID.");
                        } else {
                            validLoanId = true;
                        }
                    }

                    System.out.print("Enter member id: ");
                    int borrowMemId = input.nextInt();
                    System.out.print("Enter item id: ");
                    int itemId = input.nextInt();
                    input.nextLine();

                    String bDate = "";
                    String rDate = "";
                    boolean validDates = false;
                    DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy");

                    // loop to re-enter dates until format, year, and order are all valid
                    while (!validDates) {
                        System.out.print("Enter borrow date dd-MM-yyyy : ");
                        bDate = input.nextLine();
                        System.out.print("Enter return date dd-MM-yyyy : ");
                        rDate = input.nextLine();

                        // 1. check if the user followed the dd-MM-yyyy pattern
                        if (!bDate.matches("\\d{2}-\\d{2}-\\d{4}") || !rDate.matches("\\d{2}-\\d{2}-\\d{4}")) {
                            System.out.println("Invalid date format,\nPlease stick to dd-MM-yyyy format.");
                            continue;
                        }

                        // 2. check if year is 0000 before parsing
                        if (bDate.endsWith("-0000") || rDate.endsWith("-0000")) {
                            System.out.println("Invalid year value.");
                            continue;
                        }

                        try {
                            // 3. parse strings into dates to check real calendar days
                            LocalDate borrow = LocalDate.parse(bDate, format);
                            LocalDate ret = LocalDate.parse(rDate, format);

                            if (ret.isBefore(borrow)) {
                                // 4. stop if return date is before borrow date
                                System.out.println("Return date cannot be before borrow date O_o");
                            } else {
                                // all checks passed, exit the loop
                                validDates = true;
                            }
                        } catch (DateTimeParseException e) {
                            // 5. catches impossible dates like month 13 or day 32
                            System.out.println("Invalid date values!? \n,Please enter a real logic date.");
                        }
                    }

                    lib.borrowItem(loanId, borrowMemId, itemId, bDate, rDate);
                    break;

                case 9:
                    // return an item using loan id
                    System.out.print("Enter loan id to return: ");
                    int returnLoanId = input.nextInt();
                    input.nextLine();
                    lib.returnItem(returnLoanId);
                    break;

                case 10:
                    // print member names and details
                    System.out.println("Members list:");
                    lib.displayMembers();
                    System.out.println("\nFull details:");
                    ArrayList<Member> allMembers = lib.getMembers();
                    for (int i = 0; i < allMembers.size(); i++) {
                        System.out.println(allMembers.get(i).getDetails());
                    }
                    break;

                case 11:
                    // print all loans
                    lib.displayLoans();
                    break;

                case 0:
                    System.out.println("Goodbye :D");
                    break;

                default:
                    System.out.println("Wrong choice:( \n,Please try again.");
                    break;
            }

        }
    }
}
