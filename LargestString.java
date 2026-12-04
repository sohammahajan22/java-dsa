public class LargestString {
    public static void main  (String [] args) {
        String Name [] = {"Soham", "Bhagwat", "Mahajan"};

        String largest = Name[0];
        for(int i=0; i<Name.length; i++){
            if(largest.compareTo(Name[i]) < 0) {
                largest = Name[i];

            }
        }
        System.out.println(largest);
    }
}
