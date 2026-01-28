public class MaxSubmatrixaySum {
    public static void main(String args[]) {
        int matrix[] = { -2, -3, 4, -1, -2, 1, 5, -3 };
        int matrix1[] = { -1, -2, -3, -4 }; // O/P => -1
        getMaximumSubmatrixaySum(matrix1);
    }
    // done by self
    // Time COmplexity -> O(n3)
    /*
     * public static void getMaximumSubmatrixaySum(int matrix[]) {
     * int n = matrix.length;
     * int c = 0;
     * int sum = 0;
     * int size = (n * (n + 1)) / 2;
     * int summatrix[] = new int[size];
     * 
     * for (int i = 0; i < n; i++) {
     * for (int j = i; j < n; j++) {
     * for (int k = i; k <= j; k++) {
     * System.out.print(matrix[k] + ",");
     * sum += matrix[k];
     * }
     * System.out.print(" -> " + sum);
     * summatrix[c] = sum;
     * c++;
     * sum = 0;
     * 
     * System.out.println();
     * }
     * System.out.println();
     * }
     * 
     * System.out.print("matrixay of submatrixays sum: ");
     * for (int i = 0; i < c; i++) {
     * System.out.print(summatrix[i] + ",");
     * }
     * System.out.println();
     * 
     * int max = summatrix[0];
     * for (int i = 1; i < c; i++) {
     * if (summatrix[i] > max)
     * max = summatrix[i];
     * }
     * System.out.println("Maximum Submatrixay Sum: " + max);
     * }
     */

    // PREFIX SUM METHOD
    // Time Complexity -> O(n2)
    // public static void getMaximumSubmatrixaySum(int matrix[]) {
    // int currSum = 0;
    // int maxSum = Integer.MIN_VALUE;
    // int prefix[] = new int[matrix.length];

    // prefix[0] = matrix[0];
    // for (int i = 1; i < prefix.length; i++) {
    // prefix[i] = prefix[i - 1] + matrix[i];
    // }

    // for (int i = 0; i < matrix.length; i++) {
    // for (int j = i; j < matrix.length; j++) {
    // currSum = i == 0 ? prefix[j] : prefix[j] - prefix[i - 1];
    // if (currSum > maxSum)
    // maxSum = currSum;
    // }
    // }
    // System.out.println("Max Sum: " + maxSum);
    // }

    // Kadanae's Algorithm (Most optimized method)
    // Time Complexity => O(n)
    public static void getMaximumSubmatrixaySum(int matrix[]) {
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;

        int c = 0;
        int min = Integer.MIN_VALUE;
        for (int i = 0; i < matrix.length; i++) {
            if (matrix[i] < 0)
                c++;
            if (matrix[i] > min)
                min = matrix[i];
        }
        if (c == matrix.length)
            System.out.println("Max Submatrixay Sum: " + min);

        for (int i = 0; i < matrix.length; i++) {
            currSum = currSum + matrix[i];
            if (currSum < 0) {
                currSum = 0;
            }
            maxSum = Math.max(currSum, maxSum);
        }

        System.out.println("Maximum Submatrixay Sum: " + maxSum);
    }
}
