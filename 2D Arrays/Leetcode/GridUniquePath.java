import java.sql.Time;

public class GridUniquePath {
    public static void main(String args[]){
        int n=3,m=3;
        System.out.println(gridWays(0, 0, n, m));
    }

    // Brute Force Approach
    // Time Complexity: O(2^(n + m))
    // Space Complexity: O(n + m)
    public static int gridWays(int i,int j,int n,int m){
        //base case
        if(i == n-1 && j==m-1){ //condition for last cell
            return 1;
        }else if(i>=n || j>=n){ //boundary cross condition
            return 0;
        }

        int w1 = gridWays(i+1, j, n, m); // Down Direction
        int w2 = gridWays(i, j+1, n, m); // Right Direction
        return w1+w2;
    }
}
