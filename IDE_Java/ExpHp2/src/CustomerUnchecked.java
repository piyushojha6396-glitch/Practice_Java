public class CustomerUnchecked {

    static int bal=10000;
    public static void main(String[] args) {
        withdraw(5000);
        withdraw(300);
        withdraw(2000000);
        withdraw(2000);
    }
    public static void withdraw(int amount){
        if(amount>bal){
            throw new LowBalanaceException("Insufficient Balance");
        }
        System.out.println("Withdraw successful");
    }

}
