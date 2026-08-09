package ThrowDemo;

public class NewCheck {
    public static void main(String[] args) {
        try {
            checkAgeCal(20);
        } catch (Exception e) {
            System.out.println("checked failed "+e.getMessage());
        }
    }

    public static void checkAgeCal(int age) throws Exception{
        if(age < 0){
            throw new Exception("Age cannot be negative");
        }
        if(age < 18){
            throw new Exception("Age must be at least 18 to vote");

        }

    }

}
