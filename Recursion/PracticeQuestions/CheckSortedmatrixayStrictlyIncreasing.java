public class CheckSortedmatrixayStrictlyIncreasing {
    public static void main(String args[]) {
        int matrix[] = { 1, 2, 3, 4, 5 };
        System.out.println(checkSorted(matrix, 0));
    }

    public static boolean checkSorted(int matrix[], int idx) {
        // base case
        if (idx == matrix.length - 1) {
            return true;
        }

        // kaam
        if (matrix[idx] < matrix[idx + 1]) {
            return checkSorted(matrix, idx + 1);

        } else {
            return false;
        }
    }
}
