package Stack;

import LinkedList.Node;
import LinkedList.SinglyLinkedList;

public class LinkedStack implements Stack {
    private SinglyLinkedList list;

    public LinkedStack() {
        this.list = new SinglyLinkedList();
    }

    @Override
    public void push(Object value) {
        list.prepend(value);
    }

    @Override
    public Object pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        Node removed = list.removeFirst();
        if (removed != null) {
            return removed.getValue();
        }
        return null;
    }

    @Override
    public Object peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        Node topNode = list.getHead();
        if (topNode != null) {
            return topNode.getValue();
        }
        return null;
    }

    @Override
    public boolean isEmpty() {
        return list.isEmpty();
    }

    @Override
    public int size() {
        return list.getLength();
    }

    public void printStack() {
        System.out.print("Stack (top -> bottom): ");
        list.printList();
    }
}
