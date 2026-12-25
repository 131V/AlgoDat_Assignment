package Queue;

public class EmptyQueueException extends RuntimeException {
    public EmptyQueueException() {
        super("Queue kosong");
    }

    public EmptyQueueException(String message) {
        super(message);
    }
}
