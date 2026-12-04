// Bhai easy way time complexity two pointer O(n)
// RP :- left move and  rotated 
// lp :- right move and rotated 

package ArrayList;

import java.util.ArrayList;

public class PairTwo {
         
    public static boolean Pair2(ArrayList<Integer> list, int target) {
          int bp = -1;
          int n = list.size();
           
          for(int i=0; i<list.size(); i++) {
            if(list.get(i) > list.get(i+1)) {   //breaking point
                bp = i;
                break;
            }
          } 
          int lp = bp+1; //smallest 
          int rp = bp; //largest

          while (lp != rp) {
            //case1
            if(list.get(lp) + list.get(rp) == target) {
                return true;
            }
            //case2
            if(list.get(lp) + list.get(rp) < target) {
                lp = (lp+1) % n;
            } else {
                //case3
                rp = (n+rp-1) % n;
            }
          }
          return false;
    }


     public static void main(String [] args) {
           ArrayList<Integer> list = new ArrayList<>();
           //2,5,6,0,0,1,2 = Sorted & rotated
           list.add(2);
           list.add(5);
           list.add(6);
           list.add(0);
           list.add(0);
           list.add(1);
           list.add(2);
           int target = 3;
           System.out.println(Pair2(list, target));
          
        }
    
}
