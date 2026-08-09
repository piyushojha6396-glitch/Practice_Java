package Java8;

public class FunctionalDemo {

    public static void main(String[] args) {
        System.out.println("Hello");

        Calculator c1=(a,b)->
        {
            return a+b;
        };
        int res = c1.operation(10,10);
        System.out.println(res);

        PrintName p= (name)->{
            return name+" Hello";
        };
        String name= p.printName("Piyush Kumar OJha");
        System.out.println(name);
    }

}
