public import java.util.ArrayDeque;
import java.util.Queue;

public class DemoArrayDequeQueue {
    public static void main(String[] args) {

        Queue<String> q = new ArrayDeque<>();

        q.add("Mango");
        q.add("Kiwi");
        q.add("Apple");
        q.add("Cherry");

        System.out.println("Queue: " + q);
        System.out.println("Peek: " + q.peek());
        System.out.println("Poll: " + q.poll());
        System.out.println("After poll: " + q);
    }
}
 {
    
}
