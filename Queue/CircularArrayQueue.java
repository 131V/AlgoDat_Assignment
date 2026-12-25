package Queue;

public class CircularArrayQueue implements Queue {
    private Object[] data;
    private int front;
    private int rear;
    private int size;
    private int capacity;

    public CircularArrayQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Kapasitas harus lebih dari 0");
        }
        this.capacity = capacity;
        this.data = new Object[capacity];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }

    @Override
    public void enqueue(Object value) {
        if (size == capacity) {
            System.out.println("Queue is Full! Failed to Add: " + value);
            return;
        }
        rear = (rear + 1) % capacity;
        data[rear] = value;
        size++;
    }

    @Override
    public Object dequeue() {
        if (isEmpty()) {
            throw new EmptyQueueException();
        }
        Object item = data[front];
        data[front] = null;
        front = (front + 1) % capacity;
        size--;
        return item;
    }

    @Override
    public Object peek() {
        if (isEmpty()) {
            throw new EmptyQueueException();
        }
        return data[front];
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }

    public void printQueue() {
        System.out.print("CircularArrayQueue: [ ");
        for (int i = 0; i < size; i++) {
            int index = (front + i) % capacity;
            System.out.print(data[index] + " ");
        }
        System.out.println("] (front=" + front + ", rear=" + rear + ", size=" + size + ")");
    }
}
