package Sorting;

import LinkedList.LinkedList;
import LinkedList.Node;

public class ShellSort {
    public static void sort(LinkedList list) {
        if (list.getHead() == null || list.getHead().getNext() == null) {
            return;
        }

        int n = list.getLength();
        int[] values = new int[n];
        Node current = list.getHead();
        for (int i = 0; i < n; i++) {
            values[i] = (int) current.getValue();
            current = current.getNext();
        }

        shellSort(values);

        current = list.getHead();
        for (int i = 0; i < n; i++) {
            current.setValue(values[i]);
            current = current.getNext();
        }
    }

    public static void sort(int[] data) {
        shellSort(data);
    }

    public static void shellSort(int[] data) {
        if (data == null || data.length <= 1) {
            return;
        }

        for (int gap = data.length / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < data.length; i++) {
                int temp = data[i];
                int j = i;
                while (j >= gap && data[j - gap] > temp) {
                    data[j] = data[j - gap];
                    j -= gap;
                }
                data[j] = temp;
            }
        }
    }
}
