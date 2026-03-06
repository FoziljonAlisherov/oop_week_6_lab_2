package org.example;
class Manager extends Employee {

    public Manager(String name, int employeeID, double salary) {
        super(name, employeeID, salary);
    }

    public void assignTask(String task) {
        System.out.println(name + " assigned task: " + task);
    }

    public void approveLeave(String employeeName) {
        System.out.println(name + " approved leave for " + employeeName);
    }
}