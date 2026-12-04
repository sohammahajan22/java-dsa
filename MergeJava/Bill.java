package MergeJava;


    import java.util.*;
public class Bill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter cost of pencil: ");
        float pencil = sc.nextFloat();

        System.out.print("Enter cost of pen: ");
        float pen = sc.nextFloat();

        System.out.print("Enter cost of eraser: ");
        float eraser = sc.nextFloat();

        float total = pencil + pen + eraser;
        System.out.println("Total cost = " + total);

        // With 18% GST
        float gst = total * 0.5f;
        float final_bill = total + gst;
        System.out.println("Final bill with 18% GST = " + final_bill);
    }
}
    

