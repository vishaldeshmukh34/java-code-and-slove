
import java.util.LinkedHashMap;

public class LinkedHashmap {
    public static void main(String[] args) {
        
        // ✔ You want unique elements
        // ✔ Order does NOT matter (random output)

        LinkedHashMap<String ,String> m  = new LinkedHashMap<String, String>();

    m.put("one", "vishal");
    m.put("two", "mahesh");
    m.put("three", "aniket ");
    m.put("four", "ram");
    m.put("five", "rani");

    System.out.println(m);
    }
}
