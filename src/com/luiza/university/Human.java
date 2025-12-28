package com.luiza.university;

public abstract class Human {
    protected int age;
    protected String name;
    protected boolean registered;

    public Human(int age, String name, boolean registered) {
        this.age = age;
        this.name = name;
        this.registered = registered;
    }

    // Concrete methods
    public void greet() {
        System.out.println("Hi, my name is " + name);
    }

    public String showInfo() {
        return "Human | Name: " + name + ", Age: " + age + ", Registered: " + registered;
    }
}