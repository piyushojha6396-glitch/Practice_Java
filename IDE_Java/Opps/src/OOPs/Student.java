package OOPs;

public class Student {
    String name;
    int age;
    String course;
    Student(){
        this("Unknown", 0);
    }
    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        s1.studentDetails();
        Student s2 = new Student("Jack", 18);
        // s2.studentDetails();
        //s2.hello(s2);


    }
    void studentDetails(){
        System.out.println("Name : " + name+" age : "+age);
        hello(this);

    }
    void hello(Student s){
        System.out.println("Hello "+s.name);

    }
}
