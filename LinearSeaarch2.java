public class LinearSeaarch2 {
    public static int LinearSeaarch2(int numbers[],  int key) {

        for(int i=0; i<numbers.length; i++){
            if(numbers[i] == key) {
                return i;
            }
        }
        return -1;
    }

   public static void main(String [] args) {
     
    int numbers[] = {5, 8, 3, 9};
    int key = 5 ;

    int index = LinearSeaarch2(numbers, key);


    if(index == -1) {
        
            System.out.println("Not found ");
        } else {
            System.out.println("Key is at index : " + index);
        }
    }
}

    


   
