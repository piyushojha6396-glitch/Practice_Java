import java.util.Scanner;

public class userinput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value");
        int input= sc.nextInt();
        System.out.println(input);

        System.out.println("enter the name");
        String name = sc.nextLine();


    }
}
