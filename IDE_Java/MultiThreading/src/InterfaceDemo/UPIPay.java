package InterfaceDemo;

public class UPIPay implements Payment {
    @Override
    public void pay() {
        System.out.println("Payment using UPI..");
    }
}
