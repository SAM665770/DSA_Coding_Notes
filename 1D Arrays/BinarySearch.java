public class BinarySearch {
    public static void main(String args[]) {
        int matrix[] = { 2, 4, 6, 8, 10, 12, 14 };
        int result = binarySeach(matrix, 10);
        if (result != -1)
            System.out.println("Element found at index: " + result);
        else
            System.out.println("Element not present in matrixay");
    }

    public static int binarySeach(int matrix[], int key) {
        int n = matrix.length;
        int s = 0;
        int e = n - 1;
        while (s <= e) {
            int mid = (s + e) / 2;
            if (key == matrix[mid])
                return mid;
            else if (key > matrix[mid])
                s = mid + 1;
            else
                e = mid - 1;
        }
        return -1;
    }
}