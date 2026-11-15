public class SortingMain{
    public static void main(String[] args){
        int[] data ={5, 9, 7, 3, 1, 8, 2, 6, 4};

        LinkedList list1 = new LinkedList();
        LinkedList list2 = new LinkedList();
        LinkedList list3 = new LinkedList();
        LinkedList list4 = new LinkedList();
        LinkedList list5 = new LinkedList();

        for (int i = 0; i < data.length; i++){
            list1.insert(data[i]);
            list2.insert(data[i]);
            list3.insert(data[i]);
            list4.insert(data[i]);
            list5.insert(data[i]);
        }

        System.out.print("Initial Data   : ");
        list1.display();

        BubbleSort.sort(list1);
        System.out.print("Bubble Sort    : ");
        list1.display();

        SelectionSort.sort(list2);
        System.out.print("Selection Sort : ");
        list2.display();

        InsertionSort.sort(list3);
        System.out.print("Insertion Sort : ");
        list3.display();

        MergeSort.sort(list4);
        System.out.print("Merge Sort     : ");
        list4.display();

        QuickSort.sort(list5);
        System.out.print("Quick Sort     : ");
        list5.display();
    }
}