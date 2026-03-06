package org.example;

class Guest extends Person {

    public Guest(String name, int id, int age) {
        super(name, id, age);
    }

    public void viewCatalog() {
        System.out.println(name + " is viewing the library catalog.");
    }

}
