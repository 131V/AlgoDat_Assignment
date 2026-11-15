public class MergeSort{
    public static void sort(LinkedList list){
        if (list.head == null || list.head.next == null) return;

        list.head = mergeSort(list.head);

        Node tail = list.head;
        while (tail != null && tail.next != null){
            tail = tail.next;
        }
        list.tail = tail;
    }

    private static Node mergeSort(Node head){
        if (head == null || head.next == null){
            return head;
        }

        Node mid = getMiddle(head);
        Node rightHead = mid.next;
        mid.next = null;

        Node left = mergeSort(head);
        Node right = mergeSort(rightHead);

        return merge(left, right);
    }

    private static Node getMiddle(Node head){
        Node slow = head;
        Node fast = head.next;
        while (fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    private static Node merge(Node left, Node right){
        if (left == null) return right;
        if (right == null) return left;

        Node result;
        if ((int) left.data <= (int) right.data){
            result = left;
            result.next = merge(left.next, right);
        } else{
            result = right;
            result.next = merge(left, right.next);
        }
        return result;
    }
}