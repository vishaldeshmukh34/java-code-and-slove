import java.util.LinkedHashSet;

public class DemoLinkedHashSet {
    public static void main(String[] args) {

        LinkedHashSet<String> lhs = new LinkedHashSet<>();

        lhs.add("Mango");
        lhs.add("Apple");
        lhs.add("Kiwi");
        lhs.add("Mango");  // duplicate ignored

        System.out.println("LinkedHashSet: " + lhs);
    }
}
