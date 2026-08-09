package ThrowDemo;

public class ThrowTest {
    public static void main(String[] args) throws Exception {
        try {
            withdraw(1000,2000);
        }
        catch (Exception e){
            System.out.println("Error "+e.getMessage());
        }

    }
    public static void withdraw(int bal, int amt) throws Exception{
        if (amt > bal){
            throw new Exception("Insufficient Balance");
        }
        System.out.println("Withdrawal successful");
        }

}
