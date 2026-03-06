package org.example;

public class Librarian extends Person {
    public Librarian(String name, int id, int age){
        super(name, id, age);
    }
    public void addBook(String bookName) {
        System.out.println(name + " added book: " + bookName);
    }

    public void removeBook(String bookName) {
        System.out.println(name + " removed book: " + bookName);
    }

    public void issueBook(String bookName, String memberName) {
        System.out.println(name + " issued \"" + bookName + "\" to " + memberName);
    }
}
