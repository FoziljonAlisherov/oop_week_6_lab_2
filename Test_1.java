package org.example;

public class Test_1 {
    public static void main(String[] args) {
        Librarian librarian = new Librarian("Ali", 101, 35);
        Member member = new Member("Sara", 201, 20);
        Guest guest = new Guest("John", 301, 28);

        System.out.println("Librarian Info");
        librarian.displayInfo();
        librarian.addBook("Java Programming");
        librarian.issueBook("Java Programming", "Sara");

        System.out.println("\nMember Info ");
        member.displayInfo();
        member.borrowBook("Java Programming");
        member.viewBorrowedBooks();
        member.returnBook("Java Programming");

        System.out.println("\n Guest Info ");
        guest.displayInfo();
        guest.viewCatalog();
    }
}
