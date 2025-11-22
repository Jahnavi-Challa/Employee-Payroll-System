package com.demo;

public class PartTimeEmployee extends Employee{
	
	double hourlyRate;
    int hoursWorked;

    public PartTimeEmployee(int id, String name, double hourlyRate, int hoursWorked) {
        super(id, name);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Part-Time | Hourly Rate: " + hourlyRate + ", Hours Worked: " + hoursWorked);
    }

}
