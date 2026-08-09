package OOPs;

public class Car {
    // fields, attributes, properties

    String color;
    String brand;

    int speed;

    public static void main(String[] args) {
        Car car1 = new Car();
        car1.color = "Red";
        car1.brand = "Toyota";
        car1.speed = 120;
        car1.run();

        System.out.println("Car 1: " + car1.color + " " + car1.brand + " with speed " + car1.speed);

        Car car2 = new Car();
        car2.color = "Blue";
        car2.brand = "Honda";
        car2.speed = 100;

        car2.run();

        System.out.println("Car 2: " + car2.color + " " + car2.brand + " with speed " + car2.speed);
    }

    // behaviour(methods)

    public void run(){
        System.out.println("Car is running "+ speed);
    }


}
