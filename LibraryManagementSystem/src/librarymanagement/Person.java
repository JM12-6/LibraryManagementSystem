package librarymanagement;

// Represents a person in the library system
public abstract class Person{
    
    // Stores the basic information of a person
     private int id;
    private String name;
    private String phone;

    // Initializes a person with ID, name, and phone number
    public Person(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }
    
    public void setName(String name) {
    this.name = name;
}

    public void setPhone(String phone) {
    this.phone = phone;
}

    // Returns the person's role
    public abstract String getRole();
}