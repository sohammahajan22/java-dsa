import java.util.Deque;
import java.util.LinkedList;


public class Deque2 {

    static class MyStack {
        
        Deque<Integer> deque = new LinkedList<>();
        public void add(int data) {
            deque.addLast(data);
        }
        public int remove() {
            return deque.removeLast();
        }
        public int peek() {
            return deque.getFirst();
        }
    }
    public static void main(String [] args) {

       MyStack q = new MyStack();
        q.add(1);
        q.add(2);
        q.add(3);
       

        System.out.println("Peek = " + q.peek());

        System.out.println(q.remove());
        System.out.println(q.remove());
        System.out.println(q.remove());
        
    }
}