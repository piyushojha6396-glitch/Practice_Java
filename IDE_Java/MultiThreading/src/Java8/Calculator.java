package Java8;


// lamda is function without name
@FunctionalInterface
public interface Calculator {

    public int operation(int a,int b);  // one abstract method...

    default void sum() {
        System.out.println();
    }

}
