package org.cfs;

public class Student {

    Course course;

    public Student() {

    }
    public Student(Course course) {
        System.out.println("Using constructor");
        this.course = course;
    }
    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        System.out.println("Using Setter");
        this.course = course;
    }
    void learing(){
        course.start();
        System.out.println("learning started...");
    }
}
