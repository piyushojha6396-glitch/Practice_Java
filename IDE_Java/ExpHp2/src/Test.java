public class Test {
    public static void main(String[] args) {
        int a=10;
        int b=0;

        System.out.println("before try...");

        try{
            int res= a/b;
            System.out.println("after try...");
        }
        catch(ArithmeticException e){
            System.out.println("cannot divide by zero");
        }
        System.out.println("Programe end...");
    }
}
