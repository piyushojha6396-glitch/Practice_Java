package AbstractDemo;

public abstract class Payment {

    Payment() {
        System.out.println("Constructor loading....");
    }
    abstract void pay(); // depanded on child so therefore iska object nii ban sakta...


    public void invoice(){
        System.out.println("bill generated....");
    }

}
