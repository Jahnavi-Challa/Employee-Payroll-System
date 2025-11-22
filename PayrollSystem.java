package com.demo;

import java.util.ArrayList;
import java.util.List;

public class PayrollSystem {
	  List<Employee> employees = new ArrayList<>();

	    public void addEmployee(Employee e) {
	        employees.add(e);
	    }

	    public void showAllEmployees() {
	        if (employees.isEmpty()) {
	            System.out.println("No employees added yet.");
	            return;
	        }

	        for (Employee e : employees) {
	            e.displayInfo();
	        }
	    }

	    public Employee findEmployee(int id) {
	        for (Employee e : employees) {
	            if (e.id == id) {
	                return e;
	            }
	        }
	        return null;
	    }

}
