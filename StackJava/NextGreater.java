package StackJava;

import java.util.Stack;

public class NextGreater {

    public static void main(String [] args) {
        int arr[] = {6, 8, 0, 1, 3};
         Stack<Integer> s = new Stack<>();
        int nxtGreater[] = new int[arr.length];

         for(int i=arr.length-1; i>=0; i--) {   

           while(!s.isEmpty() && arr[s.peek()] <= arr[i]) {
             //4   s.pop();
           } 

           //2 if-else
            if(s.isEmpty()) { 
                nxtGreater[i] = -1;
            } else {
                nxtGreater[i] = arr[s.peek()];
            }

            //3 push in s
            s.push(i);
        }

        for(int i=0; i<nxtGreater.length; i++) {
              System.out.print(nxtGreater[i]+" ");
        } 
        System.out.println();
        //next greater right
        //next greater left
        //next Smaller right
        //next Smaller left
    }
}
