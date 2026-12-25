package Sorting;

import LinkedList.LinkedList;
import LinkedList.Node;

public class BubbleSort {
    public static void sort(LinkedList list) {
        if (list.getHead() == null || list.getHead().getNext() == null) {
            return;
        }

        boolean swapped;
        do {
            swapped = false;
            Node current = list.getHead();
            while (current.getNext() != null) {
                Node next = current.getNext();
                if ((int) current.getValue() > (int) next.getValue()) {
                    Object temp = current.getValue();
                    current.setValue(next.getValue());
                    next.setValue(temp);
                    swapped = true;
                }
                current = next;
            }
        } while (swapped);
    }

    public static void sort(int[] data) {
        if (data == null || data.length <= 1) {
            return;
        }
        int n = data.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (data[j] > data[j + 1]) {
                    int temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }
}
