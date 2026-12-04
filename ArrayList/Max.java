
package ArrayList;

    /*public class Reverse {
    public static void main(String [] args) {

        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);8 
        list.add(3);
        list.add(4);
        list.add(5);
        //reverse java
        for(int i=list.size()-1; i>= 0; i--) {
            System.out.print(list.get(i)+" ");
            
        }
         System.out.println();
    }
    
} */


import java.util.ArrayList;

public class Max {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);

        int max = Integer.MIN_VALUE;

        for(int i = 0; i < list.size(); i++) {
            if(max < list.get(i)) {
                max = list.get(i);
            }
        }

        System.out.println("max element " + max);
    }
}



import java.util.ArrayList;
import java.util.Stack;


public class StackB {
    static ArrayList<Integer> list = new ArrayList<>();
    public static boolean isEmpty() {
        return list.size() == 0;

    }
    //push
    public static void push(int data) {
        list.add(data);
    }
    //pop
     public static int pop() {
        int top = list.get(list.size() -1);
        list.remove(list.size()-1);
        return top;
    }
    //peek
    public static int peek() {
      return list.get(list.size() -1);
    }
}
public static void main(String [] args) {
    Stack s = new Stack();
    s.push(1);
    s.push(2);
    s.push(3);

    while(!s.isEmpty()) {
        System.out.println(s.peek());
        s.pop();
    }
}
   