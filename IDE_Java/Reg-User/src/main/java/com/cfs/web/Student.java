package com.cfs.web;

public class Student {
    public final String name;
    public final String rollno;
    public final String course;
    public final int marks;

    public Student(String name, String rollno, String course, int marks) {
        this.name = name;
        this.rollno = rollno;
        this.course = course;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public String getRollno() {
        return rollno;
    }

    public String getCourse() {
        return course;
    }

    public int getMarks() {
        return marks;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", rollno='" + rollno + '\'' +
                ", course='" + course + '\'' +
                ", marks=" + marks +
                '}';
    }
}
