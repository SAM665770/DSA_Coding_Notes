import java.util.*;

public class LinearSearch {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int matrix[] = { 2, 4, 6, 8, 10, 12, 14, 16 };

        System.out.println(linearSearch(matrix, 10));
        sc.close();
    }

    public static int linearSearch(int matrix[], int key) {
        for (int i = 0; i < matrix.length; i++) {
            if (matrix[i] == key)
                return i;
        }
        return -1;
    }
}
