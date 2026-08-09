package OOPs;

class Species {

    void fly() {
        System.out.println("Species is flying");
    }
}



public class Animal extends Species {

    void eat(){
        System.out.println("Animal is eating...");
    }
    void sound(){
        System.out.println("Animal is sounding...");
    }

    @Override
    void fly() {
        System.out.println("not supported");
    }

    public static void main(String[] args) {

    }
}
class Dog extends Animal{

    @Override
    void sound(){
        System.out.println("barking... dog");
    }

}
