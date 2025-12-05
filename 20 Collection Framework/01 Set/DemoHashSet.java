import java.util.HashSet;

public class DemoHashSet {
    public static void main(String[] args) {

        HashSet<String> hs = new HashSet<>();

        hs.add("Mango");
        hs.add("Apple");
        hs.add("Kiwi");
        hs.add("Mango");   // duplicate, will be ignored

        System.out.println("HashSet: " + hs);
    }
}
