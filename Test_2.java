package org.example;

public class Test_2 {
    public static void main(String[] args) {
        Manager manager = new Manager("Mr. Hasan", 1, 5000);
        Developer developer = new Developer("Dilshod", 2, 3000);
        Intern intern = new Intern("Madina", 3, 1000);

        System.out.println(" Manager Info");
        manager.displayInfo();
        manager.assignTask("Develop login system");
        manager.approveLeave("Dilshod");

        System.out.println("\nDeveloper Info ");
        developer.displayInfo();
        developer.writeCode();
        developer.fixBug();

        System.out.println("\n Intern Info ");
        intern.displayInfo();
        intern.attendTraining();
        intern.submitReport();
    }
}
