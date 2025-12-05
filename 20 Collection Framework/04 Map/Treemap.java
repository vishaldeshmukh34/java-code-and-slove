import java.util.TreeMap;


public class Treemap {
    public static void main(String[] args) {
        
        // ✔ You want unique elements
        // ✔ Order does NOT matter (random output)

        TreeMap<String ,String> m  = new TreeMap<String, String>();

    m.put("one", "vishal");
    m.put("two", "mahesh");
    m.put("three", "aniket ");
    m.put("four", "ram");
    m.put("five", "rani");

    System.out.println(m);
    }
}
