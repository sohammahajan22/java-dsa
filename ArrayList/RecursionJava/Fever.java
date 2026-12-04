package ArrayList.RecursionJava;
import java.util.*;

public class Fever {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double temp = sc.nextDouble();
        if (temp > 100) {
            System.out.println("you have a fever");
        } else {
            System.out.println("you have not fever");
        }
        sc.close();
    }
}