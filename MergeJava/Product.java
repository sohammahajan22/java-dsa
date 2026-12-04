package MergeJava;

Product java {
 public static int multiply(int a, int b) {  // ← Ye actual multiplication function
        int Product = a * b;
        return Product;
    }

    public static void main(String [] args) {
        int a = 3;
        int b = 5;

        int prod = multiply(a, b);
        System.out.println("a * b = " + prod);
        prod = multiply(30, 50);
        System.out.println("a * b = " + prod);
    }
}



    

