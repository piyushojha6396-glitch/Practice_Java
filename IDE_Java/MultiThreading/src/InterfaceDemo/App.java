package InterfaceDemo;

public class App {
    public static void main(String[] args) {
        Payment p1 = new UPIPay();
        p1.pay();

        Payment p2 = new CardPayment();
        p2.pay();
        System.out.println(Payment.x);

    }


}
