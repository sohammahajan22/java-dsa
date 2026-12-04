package BackTrakingJava;

public class largest {
   
    public static void main(String[] args) {
       int A = 10;
       int B = 20;
       int C = 30;

       if (A >= B && A >= C) {
         System.out.println("A is the Largest");
       }
         else if (B >= A && B >= C) {
            System.out.println("B is the Largest");
         }
           else {
               System.out.println("C is the Largest");
           }
    }
}
    
