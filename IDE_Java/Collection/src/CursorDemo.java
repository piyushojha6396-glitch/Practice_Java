import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class CursorDemo {
    public static void main(String[] args) {
        ArrayList<String> list= new ArrayList<>(Arrays.asList("a","b","c","d","e"));

        Iterator<String> iterator = list.iterator();
        while(iterator.hasNext()){
            String s = iterator.next();

        }
    }
}
