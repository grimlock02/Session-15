import java.util.PriorityQueue;

public class PriorityQueueJava {

    public static void main(String[] args) {

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.offer(50);
        pq.offer(10);
        pq.offer(30);
        pq.offer(20);

        System.out.println("Isi Priority Queue : " + pq);

        System.out.println("Data dengan prioritas tertinggi : " + pq.peek());

        System.out.println("Menghapus : " + pq.poll());

        System.out.println("Priority Queue setelah dihapus : " + pq);

    }

}