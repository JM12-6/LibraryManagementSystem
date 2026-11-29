package librarymanagement;

import java.util.Date;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);
    static Library library = new Library();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Add DVD");
            System.out.println("3. Add Magazine");
            System.out.println("4. Register Adult Member");
            System.out.println("5. Register Child Member");
            System.out.println("6. Borrow Item");
            System.out.println("7. Return Item");
            System.out.println("8. Search Item");
            System.out.println("9. Display All Items");
            System.out.println("10. Display All Members");    
            System.out.println("11. Edit Item");
            System.out.println("12. Delete Item");
            System.out.println("13. Edit Member");
            System.out.println("14. Delete Member");
            System.out.println("0. Exit");
            

            System.out.print("Enter your choice: ");
            choice = readInt();

            switch (choice) {

                case 1: addBook(); break;
                case 2: addDVD(); break;
                case 3: addMagazine(); break;
                case 4: addAdultMember(); break;
                case 5: addChildMember(); break;
                case 6: borrowItem(); break;
                case 7: returnItem(); break;
                case 8: searchItem(); break;
                case 9: displayItems(); break;
                case 10: displayMembers(); break;
                case 11: editItem(); break;
                case 12: deleteItem(); break;
                case 13: editMember(); break;
                case 14: deleteMember(); break;
                case 0: System.out.println("Thank you for using the library system!"); break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }

    public static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }

    public static void addBook() {

        System.out.print("Enter ID: ");
        int id = readInt();

        System.out.print("Enter title: ");
        String title = input.nextLine();

        System.out.print("Enter year: ");
        int year = readInt();

        System.out.print("Enter author: ");
        String author = input.nextLine();

        System.out.print("Enter ISBN: ");
        String isbn = input.nextLine();

        Book book = new Book(id, title, year, author, isbn);

        library.addItem(book);
    }

    public static void addDVD() {

        System.out.print("Enter ID: ");
        int id = readInt();

        System.out.print("Enter title: ");
        String title = input.nextLine();

        System.out.print("Enter year: ");
        int year = readInt();

        System.out.print("Enter duration in minutes: ");
        int duration = readInt();

        DVD dvd = new DVD(id, title, year, duration);

        library.addItem(dvd);
    }

   public static void addMagazine() {

    System.out.print("Enter ID: ");
    int id = readInt();

    System.out.print("Enter title: ");
    String title = input.nextLine();

    System.out.print("Enter year: ");
    int year = readInt();

    System.out.print("Enter issue number: ");
    int issue = readInt();

    library.addItem(new Magazine(id, title, year, issue));
}

    public static void addAdultMember() {

        System.out.print("Enter member ID: ");
        int id = readInt();

        System.out.print("Enter name: ");
        String name = input.nextLine();

        System.out.print("Enter phone: ");
        String phone = input.nextLine();

        AdultMember member = new AdultMember(
                id, name, phone, new Date()
        );

        library.registerMember(member);
    }

    public static void addChildMember() {

        System.out.print("Enter member ID: ");
        int id = readInt();

        System.out.print("Enter name: ");
        String name = input.nextLine();

        System.out.print("Enter phone: ");
        String phone = input.nextLine();

        System.out.print("Enter guardian name: ");
        String guardian = input.nextLine();

        ChildMember member = new ChildMember(
                id, name, phone, new Date(), guardian
        );

        library.registerMember(member);
    }

    public static void borrowItem() {

        System.out.print("Enter member ID: ");
        int memberId = readInt();

        System.out.print("Enter item ID: ");
        int itemId = readInt();

        library.borrowItem(memberId, itemId);
    }

    public static void returnItem() {

        System.out.print("Enter item ID: ");
        int itemId = readInt();

        library.returnItem(itemId);
    }

    public static void searchItem() {

        System.out.print("Enter title to search: ");
        String title = input.nextLine();

        ArrayList<LibraryItem> results = library.searchByTitle(title);

        if (results.isEmpty()) {
            System.out.println("No items found.");
        } 
        else {
            for (LibraryItem item : results) {
                System.out.println(item);
            }
        }
    }

    public static void displayItems() {

        ArrayList<LibraryItem> items = library.getItems();

        if (items.isEmpty()) {
            System.out.println("No items in the library.");
        } else {
            for (LibraryItem item : items) {
                System.out.println(item);
            }
        }
    }

    public static void displayMembers() {

        ArrayList<Member> members = library.getMembers();

        if (members.isEmpty()) {
            System.out.println("No registered members.");
        } else {
            for (Member member : members) {
                System.out.println("ID: " + member.getId()+ " | Name: " + member.getName()+ " | Role: " + member.getRole());
            }
        }
    }
}