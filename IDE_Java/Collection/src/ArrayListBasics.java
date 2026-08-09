import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ArrayListBasics {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        System.out.println(list);
        System.out.println(list.get(2));
        System.out.println(list.size());

        ArrayList<String> names = new ArrayList<>();
        names.add("John");
        names.add("Sarah");
        names.add("James");
        names.add("Julie");
        System.out.println(names);
        names.add(2,"E");
        System.out.println(names);

        String[] str= {"A","B","C","D","E"};
        List<String> list1 = new ArrayList<>(Arrays.asList(str));
        System.out.println(list1);
        Collections.sort(names);


    }
}
