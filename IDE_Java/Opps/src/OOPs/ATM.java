package OOPs;

public class ATM {
    private String accountHolderName;
    private double balance;

    ATM(String accountHolderName, double balance) {
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    public static void main(String[] args) {
        ATM atm = new ATM("John Smith", 5000);
        atm.displayBalance();
    }
     void  displayBalance() {
         System.out.println("Your current balance is: " + balance);
     }


}
