package Sorting;

public class CountingSort {
    public static void main(String args[]) {
        int matrix[] = { 1, 4, 1, 3, 2, 4, 3, 7 };
        countingSort(matrix);
        for (int i = 0; i < matrix.length; i++) {
            System.out.print(matrix[i] + " ");
        }
    }

    public static void countingSort(int[] matrix) {
        int largest = Integer.MIN_VALUE;
        for (int i = 0; i < matrix.length; i++) {
            largest = Math.max(matrix[i], largest);
        }

        int count[] = new int[largest + 1];

        // for counting frequency
        for (int i = 0; i < matrix.length; i++) {
            count[matrix[i]]++;
        }

        // for sorting
        int j = 0;
        for (int i = 0; i < count.length; i++) {
            while (count[i] > 0) {
                matrix[j] = i;
                j++;
                count[i]--;
            }
        }
    }
}
