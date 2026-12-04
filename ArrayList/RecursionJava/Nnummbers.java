package ArrayList.RecursionJava;
  
public class Nnummbers {
    /*public static void printSum(int i, int n, int Sum) {
        if (i == n) {
            Sum += i;
            System.out.println(Sum);
            return;
        }
        Sum += i;
        printSum(i + 1, n, Sum);
        

    }
    public static void main(String [] args) {
        printSum(1, 5, 0);
    }
     */
    //-----------------------------------------------------------------------------------------
    // Print factorial of numbers 
    // 5 * 4 * 3 * 2 * 1 * 0
    // Output = 120

    /*public static int calcfactorial(int n) {
        if (n == 1 || n == 0) {
            return 1;
        }
        int fact_nm1 = calcfactorial(n-1);
        int fact_n = n * fact_nm1;
        return fact_n;
    }
    public static void main(String [] args) {
        int n  = 5;
        int ans = calcfactorial(n);
        System.out.println(ans);
    }
        /* */

//----------------------------------------------------------------------------------------------------

//Q :- Print the Fibonacci sequence till nth term*
/* output :- 0
             1
             2
             3
             4
             5
            

public static void printFib(int a, int b, int n) {
    if(n == 0) {
        return;
    
}

   int c = a + b;
   System.out.println(c);
   printFib(b, c, n-1);
}
   public static void main(String [] args)  {
    int a = 0;
    int b = 1;
    System.out.println(a);
    System.out.println(b);
    int n = 6;
    printFib(a, b, n-2);
    
     }
   
/* */

   public static int calcPower(int x, int n) {
    if(n == 0) {
       return 1;
    }
    if(x == 0) {
        return 0;
    }
    
    int xPownm1 = calcPower(x, n-1);
    int xPown = x * xPownm1;
    return xPown;

   }
   public static void main(String [] args) {
    int x = 2, n = 5;
    int ans = calcPower(x, n);
    System.out.println(ans);
   }
    }
    