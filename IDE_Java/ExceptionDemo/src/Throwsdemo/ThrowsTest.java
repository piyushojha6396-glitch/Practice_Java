package Throwsdemo;

public class ThrowsTest {
    public static void main(String[] args) {
        m1();
        System.out.println("main started");

    }

    public static void m1(){
        m2();
        System.out.println("m1 started");

    }
    public static void m2(){
        m3();
        System.out.println("m2 started");
    }
    public static void m3(){
        System.out.println(10/0);

        System.out.println("m3 started");
    }


}
