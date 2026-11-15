public class InsertionSort{
    public static void sort(LinkedList list){
        if (list.head == null || list.head.next == null) return;

        Node sorted = null;
        Node current = list.head;

        while (current != null){
            Node next = current.next;

            if (sorted == null || (int) current.data < (int) sorted.data){
                current.next = sorted;
                sorted = current;
            } else{
                Node temp = sorted;
                while (temp.next != null && (int) temp.next.data <= (int) current.data){
                    temp = temp.next;
                }
                current.next = temp.next;
                temp.next = current;
            }

            current = next;
        }

        list.head = sorted;
        Node tail = sorted;
        while (tail != null && tail.next != null){
            tail = tail.next;
        }
        list.tail = tail;
    }
}