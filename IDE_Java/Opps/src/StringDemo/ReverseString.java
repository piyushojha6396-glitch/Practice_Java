package StringDemo;

public class ReverseString {
    public static void main(String[] args) {
        String str1 = "Piyush";

        for(int i=0;i<str1.length();i++){
            System.out.print(str1.charAt(i));
        }
        System.out.println();
        // reverse
        for(int i = str1.length()-1;i>=0;i--){
            System.out.print(str1.charAt(i));
        }
        System.out.println();
        String reverseStr = "";
        for(int i=str1.length()-1;i>=0;i--){
            reverseStr += str1.charAt(i);
        }
        System.out.println(reverseStr);

    }
}
