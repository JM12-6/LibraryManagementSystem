package librarymanagement;



import java.util.Date;



public abstract class Member extends Person {

    private Date joinDate;

    private int borrowedCount;



    public Member(int id, String name, String phone, Date joinDate) {

        super(id, name, phone);

        this.joinDate = joinDate;

        this.borrowedCount = 0;

    }



    public abstract int getMaxItems();



    public boolean canBorrow() {

        return borrowedCount < getMaxItems();

    }



    public void increaseBorrowedCount() {

        if (canBorrow()) {

            borrowedCount++;

        }

    }



    public void decreaseBorrowedCount() {

        if (borrowedCount > 0) {

            borrowedCount--;

        }

    }



    public int getBorrowedCount() {

        return borrowedCount;

    }



    public Date getJoinDate() {

        return joinDate;

    }

}
