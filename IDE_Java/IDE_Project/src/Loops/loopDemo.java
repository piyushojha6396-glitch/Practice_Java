package Loops;

public class loopDemo {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
        }
        int[] arr = new int[5];
        int [] arr1= {3,4,5,6,5,7,7};
        for(int data:arr1){
            System.out.print(data + " ");
        }
    }
}
