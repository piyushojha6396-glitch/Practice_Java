public class throwdemmo {
    public static void main(String[] args) {
        validateAge(14);
        System.out.println("Programe done");

    }
    public static void validateAge(int age){
        if(age<18){
            //System.out.println(10/0);   obj created by jvm and handle by Default exception handler deh.
            throw new IllegalArgumentException("Age must be above 18");
        }
        System.out.println("Allowed Age....");
    }
}
