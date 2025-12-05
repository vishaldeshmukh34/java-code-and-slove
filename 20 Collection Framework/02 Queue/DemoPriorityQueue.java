import java.util.PriorityQueue;

public class DemoPriorityQueue {
    public static void main(String[] args) {

        PriorityQueue<String> pq = new PriorityQueue<>();

        pq.add("Mango");
        pq.add("Kiwi");
        pq.add("Apple");
        pq.add("Cherry");

        System.out.println("PriorityQueue: " + pq);
        System.out.println("Peek: " + pq.peek());
        System.out.println("Poll: " + pq.poll());
        System.out.println("After poll: " + pq);
    }
}
