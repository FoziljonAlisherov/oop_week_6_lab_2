package org.example;

public class Test_3 {
    public static void main(String[] args) {
        Electronics laptop = new Electronics(101, "Laptop", 1200.0, 24, "Dell");
        Clothing shirt = new Clothing(102, "T-Shirt", 25.0, "M", "Black");
        Book javaBook = new Book(103, "Java Basics", 40.0, "James Gosling", "123-456789");

        System.out.println(" Electronics");
        laptop.displayProductDetails();
        laptop.getWarrantyDetails();

        System.out.println("\n Clothing ");
        shirt.displayProductDetails();
        shirt.checkSizeAvailability();

        System.out.println("\n Book ");
        javaBook.displayProductDetails();
        javaBook.getAuthorInfo();
    }
}
