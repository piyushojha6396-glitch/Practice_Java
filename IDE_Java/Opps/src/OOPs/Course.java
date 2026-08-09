package OOPs;

public class Course {

    String name;

    int duration;
    Course(String name, int duration){
        System.out.println("constructor is called...");
        this.name = name;
        this.duration = duration;
    }
    public static void main(String[] args) {
        Course c1= new Course("DSA",120);
        Course c2= new Course("Java",100);
        Course c3= new Course("Python",150);
        System.out.println(c1.name);
        System.out.println(c1.duration);
        System.out.println(c2.name);
        System.out.println(c2.duration);

        System.out.println(c3.name);
        System.out.println(c3.duration);

        return;

        //c1.learn(c1);
    }
    void learn(Course c)
    {
        System.out.println("Learning course " + c.name);
        System.out.println("Learning course duration " + c.duration);
    }


}
