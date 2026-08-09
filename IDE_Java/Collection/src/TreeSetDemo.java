import java.util.Comparator;
import java.util.TreeSet;

public class TreeSetDemo {
    public static void main(String[] args) {
        TreeSet<Integer> treeSet = new TreeSet<>(Comparator.reverseOrder());
        treeSet.add(10);
        treeSet.add(20);
        treeSet.add(30);
        treeSet.add(40);


    }
}
