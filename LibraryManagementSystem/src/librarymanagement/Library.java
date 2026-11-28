package librarymanagement;



import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

public class Library {

    private String name;
    private ArrayList<LibraryItem> items;
    private ArrayList<Member> members;
    private ArrayList<Loan> loans;

    public Library() {
        this.name = "Main Library";
        items = new ArrayList<>();
        members = new ArrayList<>();
        loans = new ArrayList<>();
    }

    public Library(String name) {
        this.name = name;
        items = new ArrayList<>();
        members = new ArrayList<>();
        loans = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public ArrayList<LibraryItem> getItems() {
        return items;
    }

    public ArrayList<Member> getMembers() {
        return members;
    }

    public ArrayList<Loan> getLoans() {
        return loans;
    }

    public void addItem(LibraryItem item) {
        if (item == null) {
            System.out.println("Invalid item.");
            return;
        }

        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getId() == item.getId()) {
                System.out.println("This item ID already exists.");
                return;
            }
        }

        items.add(item);
        System.out.println("Item added successfully.");
    }

    public void registerMember(Member member) {
        if (member == null) {
            System.out.println("Invalid member.");
            return;
        }

        for (int i = 0; i < members.size(); i++) {
            if (members.get(i).getId() == member.getId()) {
                System.out.println("This member ID already exists.");
                return;
            }
        }

        members.add(member);
        System.out.println("Member registered successfully.");
    }

    public boolean borrowItem(int memberId, int itemId) {
        Member member = null;
        LibraryItem item = null;

        for (int i = 0; i < members.size(); i++) {
            if (members.get(i).getId() == memberId) {
                member = members.get(i);
                break;
            }
        }

        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getId() == itemId) {
                item = items.get(i);
                break;
            }
        }

        if (member == null || item == null) {
            System.out.println("Member or item not found.");
            return false;
        }

        if (!member.canBorrow()) {
            System.out.println("Member reached the borrowing limit.");
            return false;
        }

        if (item.getStatus() != ItemStatus.AVAILABLE) {
            System.out.println("Item is not available.");
            return false;
        }

        item.borrow(member);
        member.increaseBorrowedCount();

        Date borrowDate = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(borrowDate);
        calendar.add(Calendar.DAY_OF_MONTH, item.getLoanDays());
        Date dueDate = calendar.getTime();

        Loan loan = new Loan(borrowDate, dueDate, null, member, item);
        loans.add(loan);

        System.out.println("Item borrowed successfully.");
        System.out.println("Due date: " + dueDate);
        return true;
    }

    public boolean returnItem(int itemId) {
        for (int i = 0; i < loans.size(); i++) {
            if (loans.get(i).getItem().getId() == itemId &&
                loans.get(i).getReturnDate() == null) {

                loans.get(i).setReturnDate(new Date());
                loans.get(i).getItem().giveBack();
                loans.get(i).getMember().decreaseBorrowedCount();

                System.out.println("Item returned successfully.");
                System.out.println("Fine: " + loans.get(i).getFine());
                return true;
            }
        }

        System.out.println("No active loan found.");
        return false;
    }

    public ArrayList<LibraryItem> searchByTitle(String title) {
        ArrayList<LibraryItem> results = new ArrayList<>();

        if (title == null) {
            return results;
        }

        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getTitle().toLowerCase().contains(title.toLowerCase())) {
                results.add(items.get(i));
            }
        }

        return results;
    }
}