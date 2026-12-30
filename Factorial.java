/*public class Factorial {
    public static int Fact(int n) {
        if(n == 0) {
            return 1;
        }
        int Fn1 = Fact(n-1);
        int Fn = n * Fact(n-1);
        return Fn;

    }
    public static void main(String [] args) {
        int n = 5; 
        System.out.println(Fact (n));
    }
    
}
/* 
*/
public class Factorial {
    public static void  main(String [] args) {
        int num = 5;
        int fact = 1;
         for(int i=1; i<=num; i++) {
         }
            fact = fact * i;
        }
        System.out.print(fact);
    }
