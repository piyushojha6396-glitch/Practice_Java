package Questions;

public class Q3 {
    public static void main(String[] args) {
        try {
            int arr[] = {10,20,30};
            System.out.println(arr[4]);
        }
        catch (ArithmeticException e) {
            System.out.println("ArithmeticException handled: " + e.getMessage());
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException handled: " + e.getMessage());
        }
        catch (Exception e) {
            System.out.println("Exception handled: " + e.getMessage());
        }
        finally {
            System.out.println("finally block executed");
        }
    }
}
