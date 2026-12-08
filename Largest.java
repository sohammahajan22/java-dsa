```java
public class Largest {

    public static int getLargest(int numbers[]) {

        // Initialize largest with the smallest possible integer value
        int largest = Integer.MIN_VALUE;

        // Traverse the entire array
        for(int i = 0; i < numbers.length; i++) {

            // Check if the current element is greater than largest
            if(largest < numbers[i]) {

                // Update largest with the current element
                largest = numbers[i];
            }
        }

        // Return the largest element
        return largest;
    }

    public static void main(String[] args) {

        // Declare and initialize an array
        int numbers[] = {1, 2, 6, 3, 5};

        // Print the largest element of the array
        System.out.println("largest value is " + getLargest(numbers));
    }
}
```
