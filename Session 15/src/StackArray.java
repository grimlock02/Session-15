public class StackArray {

    int max = 5;
    int[] stack = new int[max];
    int top = -1;

    // Push
    void push(int data) {
        if (top == max - 1) {
            System.out.println("Stack Penuh");
        } else {
            stack[++top] = data;
            System.out.println(data + " berhasil ditambahkan");
        }
    }

    // Pop
    void pop() {
        if (top == -1) {
            System.out.println("Stack Kosong");
        } else {
            System.out.println(stack[top] + " dihapus");
            top--;
        }
    }

    // Peek
    void peek() {
        if (top == -1)
            System.out.println("Stack Kosong");
        else
            System.out.println("Data paling atas : " + stack[top]);
    }

    // Display
    void display() {
        System.out.println("Isi Stack :");
        for (int i = top; i >= 0; i--) {
            System.out.println(stack[i]);
        }
    }

    public static void main(String[] args) {

        StackArray s = new StackArray();

        s.push(10);
        s.push(20);
        s.push(30);

        s.display();

        s.peek();

        s.pop();

        s.display();
    }

}