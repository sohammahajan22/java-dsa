package MergeJava;


    import java.util.*;

public class LoopInput {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n;

        do {
            System.out.println("Enter your number : ");
            n = sc.nextInt();

            if (n % 10 == 0) {
                break;
            }

            System.out.println(n);

        } while (true);

        System.out.println("Loop End!");
    }
}
    

