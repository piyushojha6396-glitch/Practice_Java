public class inpExp {
    public static void main(String[] args) {
        String s1= "absc";
        try {
            int val=Integer.parseInt(s1);
            System.out.println("Parse value "+ val);
        }
        catch (Exception e) {
            System.out.println("Exception occur "+ e);
        }
    }
}
