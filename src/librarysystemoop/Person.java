package librarysystemoop;

//abstract class : Person 
public abstract class Person {

    private int id;
    private String name;
    private String phone;

    // constructor
    public Person(int i, String n, String p) {
        id = i;
        name = n;
        phone = p;
    }

    // getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    //abstract method 
    public abstract String getDetails();

}
