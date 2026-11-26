package librarymanagement;



import java.util.Date;



public class ChildMember extends Member {

    private String guardianName;



    public ChildMember(int id, String name, String phone, Date joinDate, String guardianName) {

        super(id, name, phone, joinDate);

        this.guardianName = guardianName;

    }



    public String getGuardianName() {

        return guardianName;

    }



    @Override

    public int getMaxItems() {

        return 3;

    }



    @Override

    public String getRole() {

        return "Child Member";

    }

}
