package Recursion;

public class TilingProblem {
    public static void main(String args[]) {
        System.out.println(tilingProblem(4));
    }

    public static int tilingProblem(int n) { // 2 x n (floor size)
        // base case
        if (n == 0 || n == 1)
            return 1;
        
        //kaam
        //vertical choice
        int verticalChoice = tilingProblem(n-1);

        //horizontal choice
        int horizontalChoice = tilingProblem(n-2);
        
        int totWays = verticalChoice+horizontalChoice;
        return totWays;
    }
}
