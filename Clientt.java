package com.ClassDemo;

public class Clientt {

    public static void main(String[] args) {

        Employee e1 = new Employee(111, "Mayuri", 10000);
        e1.displayData();

        System.out.println("----------------------");

        manager m1 = new manager(123, "Rahul", 10000, 3000);
        m1.displayData();
    }
}
