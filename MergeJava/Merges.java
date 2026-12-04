package MergeJava;

//Question 1 : Apply Merge sort to sort an array of Strings. (Assume that all the characters in 
///all the Strings are in lowercase). (EASY) 
 
//Sample Input 1 : arr = { "sun", "earth", "mars", "mercury" } 
//Sample Output 1 : arr = { "earth", "mars", "mercury", "sun"}

public class Merges {

    public static String[] mergeSort(String[] arr, int lo, int hi) {

        if (lo == hi) {
            String[] base = { arr[lo] };
            return base;
        }

        int mid = lo + (hi - lo) / 2;

        String[] left = mergeSort(arr, lo, mid);
        String[] right = mergeSort(arr, mid + 1, hi);

        return merge(left, right);
    }

    public static String[] merge(String[] arr1, String[] arr2) {

        int m = arr1.length;
        int n = arr2.length;

        String[] res = new String[m + n];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < m && j < n) {

            if (arr1[i].compareTo(arr2[j]) < 0) {
                res[k++] = arr1[i++];
            } else {
                res[k++] = arr2[j++];
            }
        }

        while (i < m) {
            res[k++] = arr1[i++];
        }

        while (j < n) {
            res[k++] = arr2[j++];
        }

        return res;
    }

    public static void main(String[] args) {

        String[] arr = {"sun", "earth", "mars", "mercury"};

        String[] sorted = mergeSort(arr, 0, arr.length - 1);

        for (String s : sorted) {
            System.out.println(s);
        }
    }
}