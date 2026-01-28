public class arraySortedOrNot {
    public static void main(String args[]) {
        int matrix[] = { 1, 2, 3, 4, 5 };
        System.out.println(isSorted(matrix, 0));
    }

    public static boolean isSorted(int matrix[], int i) {
        if (i == matrix.length - 1) {
            return true;
        }
        if (matrix[i] > matrix[i + 1]) {
            return false;
        } else
            return isSorted(matrix, i + 1);
    }
}
