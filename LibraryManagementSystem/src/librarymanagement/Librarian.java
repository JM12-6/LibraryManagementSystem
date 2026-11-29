package librarymanagement;

// Represents a librarian who inherits from Person
public class Librarian extends Person {

     // Stores the librarian's employee ID and work shift
    private int employeeId;
    private String shift;

    // Initializes a librarian with personal and work information
    public Librarian(int id, String name, String phone,
                     int employeeId, String shift) {

        super(id, name, phone);
        this.employeeId = employeeId;
        this.shift = shift;
    }

    public int getEmployeeID() {
        return employeeId;
    }

    public String getShift() {
        return shift;
    }

    // Returns the role of this person
    @Override
    public String getRole() {
        return "Librarian";
    }
}