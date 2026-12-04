// Merge Sort on Linked List
// 1. Base case: if list is empty or single node → already sorted
// 2. Find middle using slow-fast pointer
// 3. Break list into two halves (mid.next = null)
// 4. Recursively sort left half
// 5. Recursively sort right half
// 6. Merge two sorted halves
// Time Complexity: O(n log n)
// Space Complexity: O(log n) (recursion stack)
// Best sorting for LinkedList (no random access needed)

package LinkedListJava;

public class MergeSort {

    static class Node { 
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    static Node head;

    public void addFirst(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    public void print() {
        Node temp = head;
        while(temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    private Node getmid(Node head) {
        Node slow = head;
        Node fast = head.next;

        while(fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
     
    private Node merge(Node head1, Node head2) {
        Node mergedLL = new Node(-1);
        Node temp = mergedLL;

        while(head1 != null && head2 != null) {
            if(head1.data <= head2.data) {
                temp.next = head1;
                head1 = head1.next;
            } else {
                temp.next = head2;
                head2 = head2.next;
            }
            temp = temp.next;
        }

        while(head1 != null) {
            temp.next = head1;
            head1 = head1.next;
            temp = temp.next;
        }

        while(head2 != null) {
            temp.next = head2;
            head2 = head2.next;
            temp = temp.next;
        }

        return mergedLL.next;
    }

    public Node mergeSort(Node head) {
        if(head == null || head.next == null) {
            return head;
        }

        Node mid = getmid(head);
        Node rightHead = mid.next;
        mid.next = null;

        Node newleft = mergeSort(head);
        Node newright = mergeSort(rightHead);

        return merge(newleft, newright);
    }

    public static void main(String args[]) {

        MergeSort ll = new MergeSort();

        ll.addFirst(1);
        ll.addFirst(2);
        ll.addFirst(3);
        ll.addFirst(4);
        ll.addFirst(5);

        ll.print();

        head = ll.mergeSort(head);

        ll.print();
    }
}