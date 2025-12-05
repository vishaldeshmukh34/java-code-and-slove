import java.util.LinkedList;
import java.util.Queue;

public class QueueLinkedList {
    public static void main(String[] args) {

        Queue<String> q = new LinkedList<>();

        q.add("Mango");
        q.add("Kiwi");
        q.add("Apple");
        q.add("Cherry");

        System.out.println("Queue: " + q);
        System.out.println("Peek (front): " + q.peek());
        System.out.println("Poll (remove): " + q.poll());
        System.out.println("After poll: " + q);
    }
}
