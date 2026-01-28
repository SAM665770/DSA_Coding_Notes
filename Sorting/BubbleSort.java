package Sorting;

public class BubbleSort {
    public static void main(String args[]) {
        int matrix[] = { 5, 4, 1, 3, 2 };
        bubbleSort(matrix);
        for (int i = 0; i < matrix.length; i++) {
            System.out.print(matrix[i] + " ");
        }
    }

    public static void bubbleSort(int matrix[]) {
        int n = matrix.length;

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (matrix[j] > matrix[j + 1]) {
                    int temp = matrix[j];
                    matrix[j] = matrix[j + 1];
                    matrix[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped)
                break;
        }
    }
}
