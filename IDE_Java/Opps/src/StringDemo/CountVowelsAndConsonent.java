package StringDemo;

public class CountVowelsAndConsonent {
    public static void main(String[] args) {
        String s1 = "Ashwani";
        int cnt_vow=0;

        for(char c:s1.toCharArray()){
            if("aeiouAEIOU".indexOf(c)>=0){
                cnt_vow++;
            }
        }
        System.out.println("Vowels: "+cnt_vow);
        System.out.println("Consonent: "+(s1.length()-cnt_vow));
    }
}
