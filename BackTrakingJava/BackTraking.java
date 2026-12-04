package BackTrakingJava;

public class BackTraking {
    
    public static void changeArr(int arr[], int i, int val) {
         // base case
         if(i == arr.length) {
            printArr(arr);
            return;
         }
          arr[i] = val;
        changeArr(arr, i + 1, val + 1);
        arr[i] = arr[i] - 2;
      }
        
         public static void printArr(int arr[]) {
            for(int i=0; i<arr.length; i++) {
                System.out.print(arr [i] + " ");

            }
            System.out.println();
            
         h}
        
         public static void main(String [] args) {
            int arr[] = new int[6];
            changeArr(arr, 0,1);
            printArr(arr);
         
    }
    
}

