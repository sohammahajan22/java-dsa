public class calcSum {
    public static int calcSum(int n) {
        if(n == 1) {
            return 1;
        }
        int Snm = calcSum(n - 1);
            int Sn = n + Snm;
            return Sn   ;

        }
        public static void main(String [] args) {
            int n = 9;
            System.out.println(calcSum(n));

        }
    }
    
 

