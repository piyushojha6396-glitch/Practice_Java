import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class MapDemo {
    public static void main(String[] args) {
        Map<Integer,String> map = new HashMap<>();

        map.put(101,"Amit");
        map.put(102,"Rahul");
        map.put(103,"Aswani");
        String val= map.get(101);
        System.out.println(val);
        System.out.println(map);
    }
}
