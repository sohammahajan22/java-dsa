// print all binary strings of size N without consecutive ones 
// # Paytm...interviewQuestion



/* public class PrintBinStrings {

    public static void printBinStrings(int n, int lastPlace, String str) {

        if (n == 0) {
            System.out.println(str);
            return;
        }

        printBinStrings(n - 1, 0, str + "0");

        if (lastPlace == 0) {
            printBinStrings(n - 1, 1, str + "1");
        }
    }

    public static void main(String[] args) {
        printBinStrings(3, 1, "");
    }
}
*/

// print all binary strings of size N without consecutive zeros
public class PrintBinStrings {

    public static void printBinStrings(int n, int lastPlace, String str) {

        if (n == 0) {
            System.out.println(str);
            return;
        }

        printBinStrings(n - 1, 1, str + "1");

        if (lastPlace == 1) {
            printBinStrings(n - 1, 0, str + "0");
        }
    }

    public static void main(String[] args) {
        printBinStrings(3, 1, "");
    }
}
