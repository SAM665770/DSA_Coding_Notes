public class DiagonalSum {
    public static void main(String args[]) {
        int matrix[][] = { { 1, 2, 3, 4 },
                { 5, 6, 7, 8 },
                { 9, 10, 11, 12 },
                { 13, 14, 15, 16 } };
        getDiagonalSum(matrix);
    }

    public static void getDiagonalSum(int[][] matrix) {
        // int n = matrix.length;
        // int m = matrix[0].length;
        // int sum=0;
        // for (int i = 0; i < n; i++) {
        // for (int j = 0; j < m; j++) {
        // if (i == j)
        // sum += matrix[i][j];
        // else if (i + j == n - 1)
        // sum += matrix[i][j];
        // }
        // }
        // System.out.println("Diagonal Sum: "+sum);

        // Time Complexity => O(n)
        int sum = 0;
        for (int i = 0; i < matrix.length; i++) {
            // Primary Diagonal
            sum += matrix[i][i];

            // Secondary Diagonal
            if (i != matrix.length - 1 - i)
                sum += matrix[i][matrix.length - i - 1];
        }
        System.out.println("Diagonal Sum: " + sum);
    }
}
