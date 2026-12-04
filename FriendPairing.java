// Q = 13 Given n friends, each one can remain single or can be paired up with some other friend. Each friend can be paired only once. Find the total number of ways in which friends can remain single or can be paired up.

public class FriendPairing {
    public static int FriendPairing(int n) {
        if (n == 1 || n == 2) {
            return n;
        }
        // choince
        // single
        //int fnm1 = FriendPairing(n-1);

        // paired
        //int fnm2 = FriendPairing(n-2);
        //int PairWays = (n - 1) * fnm2;

        // totaways
       // int totways = fnm1 + PairWays;
        //return totways;
       
        return FriendPairing(n-1) + (n - 1) * FriendPairing(n - 2);

     }
    public static void main(String [] args) {
        int n = 3;
        System.out.println(FriendPairing(n));
    }
}
