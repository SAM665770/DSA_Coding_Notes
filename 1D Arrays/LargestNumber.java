
public class LargestNumber {
    public static void main(String args[]) {
        int matrix[] = { 1, 2, 6, 3, 5 };
        getLargest(matrix);
    }

    public static void getLargest(int matrix[]) {
        int max = matrix[0];
        int min = matrix[0];
        for (int i = 0; i < matrix.length; i++) {
            if (matrix[i] > max) {
                max = matrix[i];
            }
            if (matrix[i] < min) {
                min = matrix[i];
            }
        }
        System.out.println("Largest number in matrixay is: " + max);
        System.out.println("Smallest number in matrixay is: " + min);
    }
}
