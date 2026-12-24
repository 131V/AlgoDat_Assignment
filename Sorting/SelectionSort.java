package Sorting;

import LinkedList.LinkedList;
import LinkedList.Node;

public class SelectionSort {
    public static void sort(LinkedList list) {
        if (list.getHead() == null || list.getHead().getNext() == null) {
            return;
        }

        Node current = list.getHead();
        while (current != null) {
            Node min = current;
            Node next = current.getNext();

            while (next != null) {
                if ((int) next.getValue() < (int) min.getValue()) {
                    min = next;
                }
                next = next.getNext();
            }

            Object temp = current.getValue();
            current.setValue(min.getValue());
            min.setValue(temp);

            current = current.getNext();
        }
    }
}
