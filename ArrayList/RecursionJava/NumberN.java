// Question :- 5, 4, 3, 2, 1
package ArrayList.RecursionJava;

public class NumberN {
      /* public static void printNumb(int n) {
        if(n == 0) {
        return;
        }
        System.out.println(n);
        printNumb(n-1);
    }
    public static void main(String [] args) {
        int n = 5;
        printNumb(n);
    } 
    

    // this method loops throw
   public static void main(String [] args) {
    
    for(int i=6; i>=1; i--) {
        System.out.println(i);
    }
  }/* */

  public static void printNumb(int n) {
    if(n == 6) {
        return;
    }
    System.out.println(n);
    printNumb(n+1);
  }
  public static void main(String [] args) {
       int n = 1;
       printNumb(n);
  }
}
