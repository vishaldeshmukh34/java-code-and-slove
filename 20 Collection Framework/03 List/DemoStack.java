import java.util.Stack;

public class DemoStack {
    public static void main(String[] args) {

        Stack<String> st = new Stack<>();

        st.push("Mango");
        st.push("Kiwi");
        st.push("Apple");

        System.out.println("Stack: " + st);

        System.out.println("Top element: " + st.peek());
        System.out.println("Removed: " + st.pop());
        System.out.println("After pop: " + st);
    }
}
