package librarymanagement;

public class Librarian extends Person {

    private int employeeId;
    private String shift;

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

    @Override
    public String getRole() {
        return "Librarian";
    }
}