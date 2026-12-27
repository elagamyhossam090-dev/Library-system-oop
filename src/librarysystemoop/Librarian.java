package librarysystemoop;

//Librarian class inherits from Person class
public class Librarian extends Person {
    private String employeeCode;

    //constructor
    public Librarian(int i, String n, String p, String employeeCode) {
        super(i, n, p);
        this.employeeCode = employeeCode;
    }

    //setter
    public void setEmployeeCode(String employeeCode) {
        this.employeeCode = employeeCode;
    }

    //getter
    public String getEmployeeCode() {
        return employeeCode;
    }

    @Override
    public String getDetails() {
        return "Librarian ID: " + getId() + " Name: " + getName() + " Phone: " + getPhone() + " Employee code: "
                + employeeCode;
    }

}
