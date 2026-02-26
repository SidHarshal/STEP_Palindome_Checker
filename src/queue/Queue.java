package queue;

public class Queue {
    private char[] queue;
    private int front;
    private int rear;
    private int size;

    public Queue(int size) {
        this.size = size;
        queue = new char[size];
        front = -1;
        rear = -1;
    }

    // Check if queue is full
    public boolean isFull() {
        return (front == 0 && rear == size - 1) ||
                (rear + 1) % size == front;
    }

    // Check if queue is empty
    public boolean isEmpty() {
        return front == -1;
    }

    // Enqueue
    public void enqueue(char value) {
        if (isFull()) {
            return;
        }

        if (isEmpty()) {
            front = rear = 0;
        } else {
            rear = (rear + 1) % size;
        }

        queue[rear] = value;
    }

    // Dequeue
    public char dequeue() {
        if (isEmpty()) {
            return '\0';
        }
        char c = queue[front];

        if (front == rear) {  // only one element
            front = rear = -1;
        } else {
            front = (front + 1) % size;
        }
        return c;
    }

    // Display
    public void display() {
        if (isEmpty()) {
            return;
        }

        System.out.print("Queue elements: ");
        int i = front;

        while (true) {
            System.out.print(queue[i] + " ");
            if (i == rear)
                break;
            i = (i + 1) % size;
        }

        System.out.println();
    }
}


