package com.ClassDemo;

public class Employee {

    private int empID;
    private String empName;
    private double basicSalary;

    public Employee() {
        empID = 101;
        empName = "Mayuri";
        basicSalary = 10000;
    }

    public Employee(int id, String nm, double bs) {
        empID = id;
        empName = nm;
        basicSalary = bs;
    }

    public double calculateSalary() {
        double allowance = basicSalary * 0.50;
        return basicSalary + allowance;
    }

    public void displayData() {
        System.out.println("Employee Id: " + empID);
        System.out.println("Employee Name: " + empName);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Employee Total Salary: " + calculateSalary());
    }
}
