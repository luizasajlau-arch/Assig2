package com.luiza.university;

import com.luiza.university.interfaces.IStudy;

public final class Student extends Human implements IStudy {
    private final String studentId; // final field
    private String major;
    private float gpa;

    public Student(int age, String name, boolean registered, String studentId, String major, float gpa) {
        super(age, name, registered);
        this.studentId = studentId;
        this.major = major;
        this.gpa = gpa;
    }

    @Override
    public void study() {
        System.out.println(name + " is studying " + major + ".");
    }

    @Override
    public void passExam() {
        System.out.println(name + " has passed the exam with GPA: " + gpa);
    }

    // Final method
    public final void showStudentId() {
        System.out.println("Student ID: " + studentId);
    }

    @Override
    public String showInfo() {
        return "Student | Name: " + name + ", Major: " + major + ", GPA: " + gpa;
    }

    public void greet() {
    }
}