package Sorting;

public class InsertionSort {
    public static void main(String args[]) {
        int matrix[] = { 5, 7, 3, 9, 1 };
        insertionSort(matrix);
        for (int i = 0; i < matrix.length; i++) {
            System.out.print(matrix[i] + " ");
        }
    }

    public static void insertionSort(int[] matrix) {
        int n = matrix.length;
        for (int i = 1; i < n; i++) {
            int key = matrix[i];
            int j = i - 1;
            while (j >= 0 && matrix[j] > key) {
                matrix[j + 1] = matrix[j];
                j--;
            }
            // swap
            matrix[j + 1] = key;
        }
    }
}
