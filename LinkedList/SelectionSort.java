public class SelectionSort{
    public static void sort(LinkedList list){
        if (list.head == null || list.head.next == null) return;

        Node current = list.head;
        while (current != null){
            Node min = current;
            Node next = current.next;

            while (next != null){
                if ((int) next.data < (int) min.data){
                    min = next;
                }
                next = next.next;
            }

            Object temp = current.data;
            current.data = min.data;
            min.data = temp;

            current = current.next;
        }
    }
}