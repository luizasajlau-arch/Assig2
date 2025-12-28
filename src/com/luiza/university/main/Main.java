package com.luiza.university.main;

import java.util.Scanner;
import com.luiza.university.*;
import com.luiza.university.interfaces.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input for Employee
        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        System.out.print("Registered (true/false): ");
        boolean reg = sc.nextBoolean();

        // Objects
        Employee emp = new Employee(age, name, reg, "Worker", 2000);
        Student stu = new Student(18, "Saltanat", true, "ST123", "IT", 3.5f);

        // Employee methods
        emp.greet();
        System.out.println(emp.showInfo());
        emp.work();
        System.out.println("Salary: " + emp.getSalary());
        emp.study();
        emp.passExam();

        // Student methods
        stu.greet();
        System.out.println(stu.showInfo());
        stu.study();
        stu.passExam();
        stu.showStudentId();

        // Polymorphism
        IWork workEmp = emp;
        workEmp.work();
        System.out.println("Polymorphic Salary: " + workEmp.getSalary());

        IStudy studyEmp = emp;
        studyEmp.study();
        studyEmp.passExam();

        IStudy studyStu = stu;
        studyStu.study();
        studyStu.passExam();

        // Salary update
        emp.setSalary(emp.getSalary() + 500);
        System.out.println("New salary: " + emp.getSalary());

        // Employee count
        System.out.println("Employees created: " + Employee.getCount());

        sc.close();
    }
}