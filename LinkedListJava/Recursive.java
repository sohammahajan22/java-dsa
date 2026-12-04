package LinkedListJava;

public class Recursive {

    Node head;

    public int helper(Node head, int key) {
        if (head == null) {
            return -1;
        }

        if (head.data == key) {
            return 0;
        }

        int idx = helper(head.next, key);
        if (idx == -1) {
            return -1;
        }

        return idx + 1;
    }

    public int recSearch(int key) {
        return helper(head, key);
    }

    public static void main(String[] args) {
        Recursive ll = new Recursive();

        System.out.println(ll.recSearch(3));
        System.out.println(ll.recSearch(10));
    }

    class Node {
        int data;
        Node next;
    }
}
// this is code pending and code is not correct 
