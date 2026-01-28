package Recursion;

public class FriendsPairingProblem {
    public static void main(String args[]){
        System.out.println(friendsPair(3));
    }

    public static int friendsPair(int n){
        //base case
        if(n==1 || n==2){
            return n;
        }

        //kaam
        //single
        int remainSingle = friendsPair(n-1);

        //pair
        int pairUp = friendsPair(n-2);
        int pairWays = pairUp*(n-1);
        int totWays = remainSingle+pairWays;
        return totWays;
    }
}
