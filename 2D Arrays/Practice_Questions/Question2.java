
public class Question2 {
    public static void main(String args[]) {
        int[][] nums = { { 1, 4, 9 }, { 11, 4, 3 }, { 2, 2, 3 } };
        System.out.println(getRowSum(nums));
    }

    public static int getRowSum(int matrix[][]) {
        // int sum=0;
        // for(int i=0;i<matrix.length;i++){
        // for(int j=0;j<matrix[0].length;j++){
        // if(i==1)
        // sum+=matrix[i][j];
        // }
        // }
        // return sum;

        int sum = 0;
        // sum of first row elements
        for (int j = 0; j < matrix[0].length; j++) {
            sum += matrix[1][j];
        }
        return sum;

    }
}
