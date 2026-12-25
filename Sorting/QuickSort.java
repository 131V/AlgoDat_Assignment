package Sorting;

import LinkedList.LinkedList;
import LinkedList.Node;

public class QuickSort {
    public static void sort(LinkedList list) {
        if (list.getHead() == null || list.getHead().getNext() == null) {
            return;
        }
        list.setHeadAndTail(quickSort(list.getHead()));
    }

    // Partisi 3 arah: node dipisah menjadi < pivot, == pivot, dan > pivot.
    private static Node quickSort(Node head) {
        if (head == null || head.getNext() == null) {
            return head;
        }

        // Pivot diambil dari tengah agar data yang sudah terurut tidak jadi kasus terburuk
        Node slow = head;
        Node fast = head.getNext();
        while (fast != null && fast.getNext() != null) {
            slow = slow.getNext();
            fast = fast.getNext().getNext();
        }
        int pivot = (int) slow.getValue();

        Node less = new Node(0), equal = new Node(0), greater = new Node(0);
        Node lessTail = less, equalTail = equal, greaterTail = greater;

        for (Node current = head; current != null; ) {
            Node next = current.getNext();
            current.setNext(null);
            int value = (int) current.getValue();
            if (value < pivot) {
                lessTail.setNext(current);
                lessTail = current;
            } else if (value > pivot) {
                greaterTail.setNext(current);
                greaterTail = current;
            } else {
                equalTail.setNext(current);
                equalTail = current;
            }
            current = next;
        }

        Node sortedLess = quickSort(less.getNext());
        equalTail.setNext(quickSort(greater.getNext()));

        if (sortedLess == null) {
            return equal.getNext();
        }
        Node tail = sortedLess;
        while (tail.getNext() != null) {
            tail = tail.getNext();
        }
        tail.setNext(equal.getNext());
        return sortedLess;
    }

    public static void sort(int[] data) {
        if (data == null || data.length <= 1) {
            return;
        }
        quickSortArray(data, 0, data.length - 1);
    }

    // Partisi 3 arah agar data dengan banyak nilai kembar tidak menyebabkan StackOverflowError
    private static void quickSortArray(int[] data, int low, int high) {
        while (low < high) {
            int pivot = data[low + (high - low) / 2];
            int lt = low;
            int i = low;
            int gt = high;
            while (i <= gt) {
                if (data[i] < pivot) {
                    swap(data, lt++, i++);
                } else if (data[i] > pivot) {
                    swap(data, i, gt--);
                } else {
                    i++;
                }
            }
            // Rekursi pada bagian yang lebih kecil, sisanya diulang lewat loop
            if (lt - low < high - gt) {
                quickSortArray(data, low, lt - 1);
                low = gt + 1;
            } else {
                quickSortArray(data, gt + 1, high);
                high = lt - 1;
            }
        }
    }

    private static void swap(int[] data, int a, int b) {
        int temp = data[a];
        data[a] = data[b];
        data[b] = temp;
    }
}
