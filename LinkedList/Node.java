package LinkedList;

public class Node {
    private Object value;
    private Node next;

    public Node(Object value) {
        this.value = value;
    }

    public void setNext(Node node) {
        this.next = node;
    }

    public Node getNext() {
        return this.next;
    }

    public Object getValue() {
        return this.value;
    }

    public void setValue(Object value) {
        this.value = value;
    }
}
