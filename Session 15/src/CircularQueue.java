public class CircularQueue {

    int[] queue = new int[5];

    int front = -1;
    int rear = -1;

    void enqueue(int data) {

        if ((rear + 1) % queue.length == front) {
            System.out.println("Queue Penuh");
            return;
        }

        if (front == -1)
            front = 0;

        rear = (rear + 1) % queue.length;

        queue[rear] = data;

        System.out.println(data + " berhasil ditambahkan");
    }

    void dequeue() {

        if (front == -1) {
            System.out.println("Queue Kosong");
            return;
        }

        System.out.println(queue[front] + " dihapus");

        if (front == rear) {
            front = rear = -1;
        } else {
            front = (front + 1) % queue.length;
        }

    }

    void display() {

        if (front == -1) {
            System.out.println("Queue Kosong");
            return;
        }

        int i = front;

        System.out.println("Isi Circular Queue :");

        while (true) {

            System.out.println(queue[i]);

            if (i == rear)
                break;

            i = (i + 1) % queue.length;

        }

    }

    public static void main(String[] args) {

        CircularQueue cq = new CircularQueue();

        cq.enqueue(10);
        cq.enqueue(20);
        cq.enqueue(30);
        cq.enqueue(40);

        cq.display();

        cq.dequeue();

        cq.display();

    }

}