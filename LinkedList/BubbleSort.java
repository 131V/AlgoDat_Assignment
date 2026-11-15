public class BubbleSort{
    public static void sort(LinkedList list){
        if (list.head == null || list.head.next == null) return;

        boolean swapped;
        do{
            swapped = false;
            Node current = list.head;
            while (current.next != null){
                Node next = current.next;
                if ((int) current.data > (int) next.data){
                    Object temp = current.data;
                    current.data = next.data;
                    next.data = temp;
                    swapped = true;
                }
                current = next;
            }
        } while (swapped);
    }
}