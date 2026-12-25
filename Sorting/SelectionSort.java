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

    public static void sort(int[] data) {
        if (data == null || data.length <= 1) {
            return;
        }
        int n = data.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (data[j] < data[minIdx]) {
                    minIdx = j;
                }
            }
            int temp = data[i];
            data[i] = data[minIdx];
            data[minIdx] = temp;
        }
    }
}
