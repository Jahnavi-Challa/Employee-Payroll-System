package com.demo;

import java.util.Scanner;

public class EmployeePayrollSystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        PayrollSystem ps = new PayrollSystem();

        while (true) {
            System.out.println(" \n Employee Payroll System ");
            System.out.println("1. Add Full-Time Employee");
            System.out.println("2. Add Part-Time Employee");
            System.out.println("3. View All Employees");
            System.out.println("4. Calculate Salary of an Employee");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id1 = sc.nextInt();
                    System.out.print("Enter Name: ");
                    String name1 = sc.next();
                    System.out.print("Enter Basic Salary: ");
                    double basic = sc.nextDouble();

                    ps.addEmployee(new FullTimeEmployee(id1, name1, basic));
                    System.out.println("Full-Time Employee Added!");
                    break;

                case 2:
                    System.out.print("Enter ID: ");
                    int id2 = sc.nextInt();
                    System.out.print("Enter Name: ");
                    String name2 = sc.next();
                    System.out.print("Enter Hourly Rate: ");
                    double rate = sc.nextDouble();
                    System.out.print("Enter Hours Worked: ");
                    int hours = sc.nextInt();

                    ps.addEmployee(new PartTimeEmployee(id2, name2, rate, hours));
                    System.out.println("Part-Time Employee Added!");
                    break;

                case 3:
                    ps.showAllEmployees();
                    break;

                case 4:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();

                    Employee emp = ps.findEmployee(id);

                    if (emp == null) {
                        System.out.println("Employee not found!");
                    } else {
                        double salary = emp.calculateSalary();
                        System.out.println("Net Salary: ₹" + salary);
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }

	}

}
