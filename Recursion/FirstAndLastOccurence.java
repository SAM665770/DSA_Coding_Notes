package Recursion;

public class FirstAndLastOccurence {
    public static void main(String args[]) {
        int matrix[] = { 8, 3, 6, 9, 5, 10, 2, 5, 3 };
        System.out.println("First Occurence: " + firstOcc(matrix, 5, 0));
        System.out.println("Last Occurence: " + lastOcc(matrix, 5, 0));
    }

    public static int firstOcc(int matrix[], int key, int idx) {
        if (idx == matrix.length) {
            return -1;
        }
        if (matrix[idx] == key) {
            return idx;
        }
        return firstOcc(matrix, key, idx + 1);
    }

    public static int lastOcc(int matrix[], int key, int idx) {
        if (idx == matrix.length) {
            return -1;
        }
        int isFound = lastOcc(matrix, key, idx + 1);
        if (isFound == -1 && matrix[idx] == key) {
            return idx;
        }
        return isFound;
    }
}
