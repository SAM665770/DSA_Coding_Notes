public class Search2DMatrix {
    public static void main(String args[]){
        int matrix[][] = {{1,3,5,7},{10,11,16,20},{23,30,34,60}};
        int target = 30;
        // System.out.println(searchMatrix(matrix, target));
        System.out.println(searchMatrix2(matrix, target));
    }

    // Optimal Approach
    // TC => O(n+m), SC => O(1)
    public static boolean searchMatrix(int arr[][],int target){
        int row = 0;
        int col = arr[0].length-1;
        while(row<arr.length && col>=0){
            if(arr[row][col]==target)
            return true;
            else if(target>arr[row][col])
            row++;
            else
            col--;
        }
        return false;
    }

    // Best Solution
    // TC => O(log(m*n)), SC => O(1)
    public static boolean searchMatrix2(int arr[][],int target){
        int n = arr.length;
        int m = arr[0].length ;
        int s = 0;
        int e =  (n*m)-1;
        while(s<=e){
            int mid = s+(e-s)/2;
            int row = mid/m;
            int col = mid%m;
            if(arr[row][col]==target)
            return true;
            else if(target>arr[row][col])
            s=mid+1;
            else
            e=mid-1;
        }
        return false;
    }
}
