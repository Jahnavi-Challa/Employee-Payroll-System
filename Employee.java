package com.demo;

public class Employee {
	
	int id;
    String name;

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public double calculateSalary() {
        return 0; // overridden in child classes
    }

    public void displayInfo() {
        System.out.println("ID: " + id + ", Name: " + name);
    }

}
