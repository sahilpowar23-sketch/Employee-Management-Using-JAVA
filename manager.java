package com.ClassDemo;


public class manager extends Employee {

    private double incentive;

    public manager() {
        super();
        incentive = 0;
    }

    public manager(int id, String nm, double bs, double in) {
        super(id, nm, bs);
        incentive = in;
    }

    
    public void displayData() {
        super.displayData();
        System.out.println("Incentive: " + incentive);

    }
}