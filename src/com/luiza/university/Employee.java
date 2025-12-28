package com.luiza.university;

import com.luiza.university.interfaces.IWork;
import com.luiza.university.interfaces.IStudy;

public class Employee extends Human implements IWork, IStudy {
    private String job;
    private double salary;
    private static int count = 0;

    public Employee(int age, String name, boolean registered, String job, double salary) {
        super(age, name, registered);
        this.job = job;
        this.salary = salary;
        count++;
    }

    @Override
    public void work() {
        System.out.println(name + " is working as a " + job + ".");
    }

    @Override
    public double getSalary() {
        return salary;
    }

    @Override
    public void study() {
        System.out.println(name + " is studying new skills for the job.");
    }

    @Override
    public void passExam() {
        System.out.println(name + " has passed the professional exam!");
    }

    @Override
    public String showInfo() {
        return "Employee | Name: " + name + ", Job: " + job + ", Salary: " + salary;
    }

    public static int getCount() {
        return count;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void greet() {
    }
}