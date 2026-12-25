package Queue;

import LinkedList.DoubleNode;
import LinkedList.DoublyLinkedList;

public class DoublyLinkedQueue implements Queue {
    private DoublyLinkedList list;

    public DoublyLinkedQueue() {
        this.list = new DoublyLinkedList();
    }

    @Override
    public void enqueue(Object value) {
        list.append(value);
    }

    @Override
    public Object dequeue() {
        if (isEmpty()) {
            throw new EmptyQueueException();
        }
        DoubleNode removed = list.removeFirst();
        if (removed != null) {
            return removed.getValue();
        }
        return null;
    }

    @Override
    public Object peek() {
        if (isEmpty()) {
            throw new EmptyQueueException();
        }
        DoubleNode frontNode = list.getHead();
        if (frontNode != null) {
            return frontNode.getValue();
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

    public void printQueue() {
        System.out.print("DoublyLinkedQueue (front -> rear): ");
        list.printList();
    }
}
