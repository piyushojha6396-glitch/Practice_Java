package com.cfs.web;

public class Student {
    private final String name;
    private final String roll;
    private final String course;
    private final Integer marks;

    public Student(String name, String roll, String course, Integer marks) {
        this.name = name;
        this.roll = roll;
        this.course = course;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public String getRoll() {
        return roll;
    }

    public String getCourse() {
        return course;
    }

    public Integer getMarks() {
        return marks;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", roll='" + roll + '\'' +
                ", course='" + course + '\'' +
                ", marks='" + marks + '\'' +
                '}';
    }
}
