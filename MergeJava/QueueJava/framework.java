//queueC java using code java collection framework same code but change in framework

import java.util.*;

public class framework {
    public static void main(String [] args) {
       // Queue q = new Queue();
       Queue<Integer> q = new LinkedList<>();
            q.add(1);
            q.add(2);
            q.add(3);
        
            while (!q.isEmpty()) {
                System.out.println(q.peek());
                q.remove();
                
            }
    }
    
}
