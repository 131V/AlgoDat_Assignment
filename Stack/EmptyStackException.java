package Stack;

public class EmptyStackException extends RuntimeException {
    public EmptyStackException() {
        super("Stack kosong");
    }

    public EmptyStackException(String message) {
        super(message);
    }
}
