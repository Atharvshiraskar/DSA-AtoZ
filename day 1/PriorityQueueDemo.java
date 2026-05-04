import java.util.*;

public class PriorityQueueDemo {
    public static void main(String[] args) {

        // Min Heap (default)
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.add(10);
        pq.add(5);
        pq.add(20);

        System.out.println("PQ: " + pq);

        // Smallest remove hota hai
        System.out.println("Removed: " + pq.poll());

        System.out.println("After poll: " + pq);
    }
}