package examples.sorting;

import LinkedList.SinglyLinkedList;
import Sorting.BubbleSort;
import Sorting.InsertionSort;
import Sorting.MergeSort;
import Sorting.QuickSort;
import Sorting.SelectionSort;
import Sorting.ShellSort;

public class SortingMain {
    private static SinglyLinkedList buildList(int[] data) {
        SinglyLinkedList list = new SinglyLinkedList();
        for (int i = 0; i < data.length; i++) {
            list.append(data[i]);
        }
        return list;
    }

    public static void main(String[] args) {
        int[] data = {5, 9, 7, 3, 1, 8, 2, 6, 4};

        SinglyLinkedList list0 = buildList(data);
        SinglyLinkedList list1 = buildList(data);
        SinglyLinkedList list2 = buildList(data);
        SinglyLinkedList list3 = buildList(data);
        SinglyLinkedList list4 = buildList(data);
        SinglyLinkedList list5 = buildList(data);
        SinglyLinkedList list6 = buildList(data);

        System.out.print("Initial Data   : ");
        list0.printList();

        BubbleSort.sort(list1);
        System.out.print("Bubble Sort    : ");
        list1.printList();

        SelectionSort.sort(list2);
        System.out.print("Selection Sort : ");
        list2.printList();

        InsertionSort.sort(list3);
        System.out.print("Insertion Sort : ");
        list3.printList();

        MergeSort.sort(list4);
        System.out.print("Merge Sort     : ");
        list4.printList();

        QuickSort.sort(list5);
        System.out.print("Quick Sort     : ");
        list5.printList();

        ShellSort.sort(list6);
        System.out.print("Shell Sort     : ");
        list6.printList();
    }
}
