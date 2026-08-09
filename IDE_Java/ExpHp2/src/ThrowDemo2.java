public class ThrowDemo2 {
    public static void main(String[] args) {
        String pass="1234";
        checkPassword(pass);

    }
    public static void checkPassword(String pass){
        if(pass.length()<6){
            throw new RuntimeException("Password length less than 6");
        }
        System.out.println("Password is Strong");
    }
}
