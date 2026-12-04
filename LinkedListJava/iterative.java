package LinkedListJava;
// bhai isme kya hua he 0(n) me time complexity chalegi
// or jyada chahiye to hum 0(n2) se bhi chala sakte hai

public class iterative {
    public int iterative(int key) { //0(n)
        Node temp = head;
        int i = 0;
    
        while(temp != null) {
            if(temp.data == key) {
                return i;
            }
            temp = temp.next;
            i++;
        }
    }
     //key not found
    return -1;
 }
public static void main(String [] args)  { 
    LinkedList ll = new LinkedList();
    ll.addFirst(2);
    ll.addFirst(1);
    ll.addLast(4);
    ll.addLast(5);
    ll.add(2, 3);

    ll.print(); //1->2->1->4->5

    System.out.println(ll.itrSearch(3));
     System.out.println(ll.itrSearch(10));
  }
    

