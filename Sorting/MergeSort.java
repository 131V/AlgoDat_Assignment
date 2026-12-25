package Sorting;

import LinkedList.LinkedList;
import LinkedList.Node;

public class MergeSort {
    public static void sort(LinkedList list) {
        if (list.getHead() == null || list.getHead().getNext() == null) {
            return;
        }

        Node sortedHead = mergeSort(list.getHead());
        list.setHeadAndTail(sortedHead);
    }

    private static Node mergeSort(Node head) {
        if (head == null || head.getNext() == null) {
            return head;
        }

        Node mid = getMiddle(head);
        Node rightHead = mid.getNext();
        mid.setNext(null);

        Node left = mergeSort(head);
        Node right = mergeSort(rightHead);

        return merge(left, right);
    }

    private static Node getMiddle(Node head) {
        Node slow = head;
        Node fast = head.getNext();
        while (fast != null && fast.getNext() != null) {
            slow = slow.getNext();
            fast = fast.getNext().getNext();
        }
        return slow;
    }

    private static Node merge(Node left, Node right) {
        Node dummy = new Node(0);
        Node tail = dummy;

        while (left != null && right != null) {
            if ((int) left.getValue() <= (int) right.getValue()) {
                tail.setNext(left);
                left = left.getNext();
            } else {
                tail.setNext(right);
                right = right.getNext();
            }
            tail = tail.getNext();
        }

        tail.setNext(left != null ? left : right);
        return dummy.getNext();
    }

    public static void sort(int[] data) {
        if (data == null || data.length <= 1) {
            return;
        }
        int[] temp = new int[data.length];
        mergeSortArray(data, temp, 0, data.length - 1);
    }

    private static void mergeSortArray(int[] data, int[] temp, int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        mergeSortArray(data, temp, left, mid);
        mergeSortArray(data, temp, mid + 1, right);
        mergeArray(data, temp, left, mid, right);
    }

    private static void mergeArray(int[] data, int[] temp, int left, int mid, int right) {
        for (int i = left; i <= right; i++) {
            temp[i] = data[i];
        }
        int i = left;
        int j = mid + 1;
        int k = left;
        while (i <= mid && j <= right) {
            if (temp[i] <= temp[j]) {
                data[k++] = temp[i++];
            } else {
                data[k++] = temp[j++];
            }
        }
        while (i <= mid) {
            data[k++] = temp[i++];
        }
    }
}
