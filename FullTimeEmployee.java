package com.demo;

public class FullTimeEmployee extends Employee{
	
	double basicSalary;

    public FullTimeEmployee(int id, String name, double basicSalary) {
        super(id, name);
        this.basicSalary = basicSalary;
    }

    @Override
    public double calculateSalary() {
        double hra = 0.20 * basicSalary;
        double da = 0.10 * basicSalary;
        double pf = 0.12 * basicSalary;

        double gross = basicSalary + hra + da;

        double tax = 0;

        if (gross > 60000) {
            tax = 0.20 * gross;
        } else if (gross >= 30000) {
            tax = 0.10 * gross;
        }

        return gross - pf - tax;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Full-Time | Basic Salary: " + basicSalary);
    }

}
