public class Sorted {
   /*public static boolean isSorted(int arr[],  int i) {
        if(i == arr.length-1) {
            return true;
        }
        if(arr[i] > arr[i+1]) {
            return false;
        }
        return isSorted(arr, i+1);
    }
    public static void main(String [] args) {
        int arr[] = {5, 6, 7, 8, 9};
        System.out.println(isSortreted(arr, 0));
}
 
      public static int firstOccurence(int arr[], int key, int i) {
        if(i == arr.length) {
            return -1;
        }
        if(arr[i] == key) {
            return i;
        }
        return firstOccurence(arr, key, i+1);

      }
      public static void main(String [] args) {
        int arr [] = {8, 3, 6, 9, 5, 11, 2, 5, 3};
        System.out.println(firstOccurence(arr, 3,0));
      }
/* */     
      
       // last occureence
       public static int lastOccurence(int arr[], int key, int i) {
        if (i == arr.length) {
            return -1;
        }
        int isFound = lastOccurence(arr, key, i+1);
        if(isFound == -1 &&  arr[i]== key) {
            return i;

        }
        return isFound;
       }
       public static void main(String []args) {
        int arr[] = {1, 3, 6, 8};
        System.out.println(lastOccurence(arr, 5,  0));
    }
}

     