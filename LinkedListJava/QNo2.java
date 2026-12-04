package LinkedListJava;

class QNo2 {

    static class Node {
        int data;
        Node next;
    }

    static Node push(Node head, int new_data) {
        Node new_node = new Node();
        new_node.data = new_data;
        new_node.next = head;
        head = new_node;
        return head;
    }

    static void printList(Node head) {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println();
    }

    static void skipMdeleteN(Node head, int M, int N) {

        Node curr = head;
        Node t;
        int count;

        while (curr != null) {

            for (count = 1; count < M && curr != null; count++) {
                curr = curr.next;
            }

            if (curr == null)
                return;

            t = curr.next;

            for (count = 1; count <= N && t != null; count++) {
                t = t.next;
            }

            curr.next = t;

            curr = t;
        }
    }

    public static void main(String[] args) {

        Node head = null;

        int M = 2;
        int N = 3;

        head = push(head, 10);
        head = push(head, 9);
        head = push(head, 8);
        head = push(head, 7);
        head = push(head, 6);
        head = push(head, 5);
        head = push(head, 4);
        head = push(head, 3);
        head = push(head, 2);
        head = push(head, 1);

        System.out.println("Linked List:");
        printList(head);

        skipMdeleteN(head, M, N);

        System.out.println("After Deletion:");
        printList(head);
    }
}