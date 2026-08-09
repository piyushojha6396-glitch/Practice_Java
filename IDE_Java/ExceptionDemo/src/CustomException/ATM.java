package CustomException;

public class ATM {
    public static void main(String[] args) {

        try {
            withdraw(1000, 5000);
        }
        catch (InsufficientBalException e){
            System.out.println("Error "+e.getMessage());
        }

    }
    public static void withdraw(double bal, double amt) throws InsufficientBalException{
        if (amt> bal){
            throw new InsufficientBalException("Insufficient Balance " +
                    "Available bal "+ bal+ " requested amt "+ amt);
        }
        System.out.println("Withdrawal successful");
    }

}
