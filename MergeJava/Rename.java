package MergeJava;


    import java.util.*;
        public class Rename {
            public static void main(String [] args) {
                Scanner sc = new Scanner(System.in);
                int income = sc.nextInt();
                int tax;
                
                if (income < 500000) {
                    tax = 0;
            }
            else if (income >= 500000 && income < 1000000) {
                tax = (int)(0.2 * income);
            }
            else {
                tax = (int)(income * 0.3);
            }
            System.out.println("The income tax is : " + tax);
        }
    }
    
    
    
}
