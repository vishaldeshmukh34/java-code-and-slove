import java.util.TreeSet;

public class DemoTreeSet {
    public static void main(String[] args) {

        TreeSet<String> ts = new TreeSet<>();

        ts.add("Mango");
        ts.add("Apple");
        ts.add("Kiwi");
        ts.add("Cherry");
        ts.add("Mango");   // duplicate ignored

        System.out.println("TreeSet: " + ts);
    }
}
