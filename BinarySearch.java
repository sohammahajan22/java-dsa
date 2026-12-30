public class BinarySearch {
    public static int  BinarySearch(int numbers[], int key) {
        int start = 0, end = numbers.length-1;

        while(start <= end){
            int mid = (start + end) / 2;

            if(numbers[mid] == key) {
                return mid;
            }
            if(numbers[mid] < key) {
                start = mid+1;
            } else {
                end = mid-1;
            }
        }
        return -1;
    }
    public static void main(String []args){ 
        int number[] = {1, 5, 9, 14, 19};
        int key = 19;

        System.out.println("index for key is : " + BinarySearch(number, key));
    }
    
}
