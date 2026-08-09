public class ArithmeticDemo {
    public static void main(String[] args) {
        System.out.println("Before exception");

        try{
            int a = 10 / 0; // ArithmeticException---> Runtime ----> Exception

        }
        catch(Exception e) {
            System.out.println("Exception handled: "+e.getMessage());

        }
        finally {
            System.out.println("finally block");
        }
        System.out.println("After exception");
    }
}
