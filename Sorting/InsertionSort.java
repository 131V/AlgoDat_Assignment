package Sorting;

import LinkedList.LinkedList;
import LinkedList.Node;

public class InsertionSort {
    public static void sort(LinkedList list) {
        if (list.getHead() == null || list.getHead().getNext() == null) {
            return;
        }

        Node sorted = null;
        Node current = list.getHead();

        while (current != null) {
            Node next = current.getNext();

            if (sorted == null || (int) current.getValue() < (int) sorted.getValue()) {
                current.setNext(sorted);
                sorted = current;
            } else {
                Node temp = sorted;
                while (temp.getNext() != null && (int) temp.getNext().getValue() <= (int) current.getValue()) {
                    temp = temp.getNext();
                }
                current.setNext(temp.getNext());
                temp.setNext(current);
            }

            current = next;
        }

        list.setHeadAndTail(sorted);
    }

    public static void sort(int[] data) {
        if (data == null || data.length <= 1) {
            return;
        }
        for (int i = 1; i < data.length; i++) {
            int key = data[i];
            int j = i - 1;
            while (j >= 0 && data[j] > key) {
                data[j + 1] = data[j];
                j--;
            }
            data[j + 1] = key;
        }
    }
}
