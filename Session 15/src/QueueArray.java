public class QueueArray {

    int[] queue = new int[5];
    int front = 0;
    int rear = -1;
    int size = 0;

    // Enqueue
    void enqueue(int data) {

        if (size == queue.length) {
            System.out.println("Queue Penuh");
            return;
        }

        rear++;
        queue[rear] = data;
        size++;

        System.out.println(data + " berhasil ditambahkan");
    }

    // Dequeue
    void dequeue() {

        if (size == 0) {
            System.out.println("Queue Kosong");
            return;
        }

        System.out.println(queue[front] + " dihapus");
        front++;
        size--;
    }

    // Peek
    void peek() {

        if (size == 0)
            System.out.println("Queue Kosong");
        else
            System.out.println("Data depan : " + queue[front]);
    }

    // Display
    void display() {

        System.out.println("Isi Queue :");

        for (int i = front; i <= rear; i++) {
            System.out.println(queue[i]);
        }
    }

    public static void main(String[] args) {

        QueueArray q = new QueueArray();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        q.display();

        q.peek();

        q.dequeue();

        q.display();

    }

}