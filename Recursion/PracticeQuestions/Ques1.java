
public class Ques1 {
    public static void main(String args[]) {
        int matrix[] = { 3, 2, 4, 5, 6, 2, 7, 2, 2 };
        findOccurences(matrix, 2, 0);
    }

    public static void findOccurences(int matrix[], int key, int idx) {
        if (idx == matrix.length) {
            return;
        }

        if (matrix[idx] == key) {
            System.out.print(idx + " ");
        }

        findOccurences(matrix, key, idx + 1);
    }
}
