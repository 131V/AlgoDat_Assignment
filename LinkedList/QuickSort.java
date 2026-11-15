public class QuickSort{
    public static void sort(LinkedList list){
        if (list.head == null || list.head.next == null) return;
        quickSort(list.head, list.tail);
    }

    private static void quickSort(Node start, Node end){
        if (start == null || end == null || start == end || start == end.next){
            return;
        }

        Node prevPivot = null;
        Node pivot = start;
        int pivotVal = (int) start.data;

        Node j = start.next;
        while (j != null && j != end.next){
            if ((int) j.data < pivotVal){
                prevPivot = pivot;
                pivot = pivot.next;
                Object temp = pivot.data;
                pivot.data = j.data;
                j.data = temp;
            }
            j = j.next;
        }

        Object temp = start.data;
        start.data = pivot.data;
        pivot.data = temp;

        if (prevPivot != null && start != pivot){
            quickSort(start, prevPivot);
        }
        if (pivot != end && pivot.next != null){
            quickSort(pivot.next, end);
        }
    }
}