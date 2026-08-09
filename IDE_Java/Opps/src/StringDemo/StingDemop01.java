package StringDemo;

public class StingDemop01 {
    public static void main(String[] args) {
        String name1 = "Piyush";
        String name2 = new String("Piyush");
        String name3 = new String("Ojha");
        System.out.println(name2.hashCode());
        System.out.println(name1.hashCode());
        System.out.println(name3.hashCode());
        System.out.println(name2);


    }

}
