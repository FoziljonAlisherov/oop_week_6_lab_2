package org.example;

public class Person {
    protected String name;
    private int id;
    private int age;
    public Person(String name, int ID, int age){
        this.name=name;
        this.id=ID;
        this.age=age;
    }
    public void displayInfo(){
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Age: " + age);
    }

}
