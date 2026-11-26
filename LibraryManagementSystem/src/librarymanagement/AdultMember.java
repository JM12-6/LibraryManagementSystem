package librarymanagement;



import java.util.Date;



public class AdultMember extends Member {



    public AdultMember(int id, String name, String phone, Date joinDate) {

        super(id, name, phone, joinDate);

    }



    @Override

    public int getMaxItems() {

        return 5;

    }



    @Override

    public String getRole() {

        return "Adult Member";

    }

}
