package com.tcs.assignmentss.constructors;

public class Employee {

    String empName;
    int empId;
    double empSalary;
    String empDepartment;
    String empLocation; 

    Employee(String empName, int empId, double empSalary, String empDepartment, String empLocation) {
        this.empName = empName;
        this.empId = empId;
        this.empSalary = empSalary;
        this.empDepartment = empDepartment;
        this.empLocation = empLocation;
    }

    public static void main(String[] args) {

        Employee e1 = new Employee("Amit", 101, 45000.50, "HR", "Delhi");
        Employee e2 = new Employee("Neha", 102, 52000.75, "IT", "Mumbai");
        Employee e3 = new Employee("Rohan", 103, 60000.00, "Finance", "Pune");
        Employee e4 = new Employee("Kiran", 104, 48000.25, "Sales", "Bangalore");
        Employee e5 = new Employee("Sita", 105, 55000.00, "Marketing", "Hyderabad");

        System.out.println(e1.empName);
        System.out.println(e1.empId);
        System.out.println(e1.empSalary);
        System.out.println(e1.empDepartment);
        System.out.println(e1.empLocation);
        System.out.println("----------------------");

        System.out.println(e2.empName);
        System.out.println(e2.empId);
        System.out.println(e2.empSalary);
        System.out.println(e2.empDepartment);
        System.out.println(e2.empLocation);
        System.out.println("----------------------");

        System.out.println(e3.empName);
        System.out.println(e3.empId);
        System.out.println(e3.empSalary);
        System.out.println(e3.empDepartment);
        System.out.println(e3.empLocation);
        System.out.println("----------------------");

        System.out.println(e4.empName);
        System.out.println(e4.empId);
        System.out.println(e4.empSalary);
        System.out.println(e4.empDepartment);
        System.out.println(e4.empLocation);
        System.out.println("----------------------");

        System.out.println(e5.empName);
        System.out.println(e5.empId);
        System.out.println(e5.empSalary);
        System.out.println(e5.empDepartment);
        System.out.println(e5.empLocation);
        System.out.println("----------------------");
    }
}
