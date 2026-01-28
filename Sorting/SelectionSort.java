package Sorting;

public class SelectionSort {
    public static void main(String args[]) {
        int matrix[] = { 5, 7, 3, 9, 1 };
        selectionSort(matrix);
        for (int i = 0; i < matrix.length; i++) {
            System.out.print(matrix[i] + " ");
        }
    }

    public static void selectionSort(int matrix[]) {
        int n = matrix.length;
        for (int i = 0; i < n - 1; i++) {
            int min = i;
            for (int j = i + 1; j < n; j++) {
                if (matrix[j] < matrix[min])
                    min = j;
            }
            int temp = matrix[min];
            matrix[min] = matrix[i];
            matrix[i] = temp;
        }
    }
}
