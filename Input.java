import java.util.*;
public class Input {
    public static void main(String []args) {
        int marks [] = new int[50];

        Scanner sc = new Scanner(System.in);

        marks[0] = sc.nextInt();
        marks[1] = sc.nextInt();
        marks[3] = sc.nextInt();
        marks[4] = sc.nextInt();
        marks[5] = sc.nextInt();
        marks[6] = sc.nextInt();


        System.out.println("Marathi : " + marks[0]);
        System.out.println("Hindi : " + marks[1]);
        System.out.println("English : " + marks[2]);
        System.out.println("Math : " + marks[3]);
        System.out.println("Science : " + marks[4]);
        System.out.println("Social : " + marks[5]);
    


        int percentage = (marks [0] + marks[1] + marks [2] + marks[3] + marks[4] + marks[5] + marks[6]) / 6;
        System.out.println("percentage = " + percentage + "%");       

    }
}