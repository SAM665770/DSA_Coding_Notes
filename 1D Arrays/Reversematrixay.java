public class Reversematrixay {
    public static void main(String args[]) {
        int matrix[] = { 2, 4, 6, 8, 10 };
        int matrix1[] = { 2, 4, 8, 9, 1, 12, 9, 23, 54 };

        getReversematrixay(matrix1);
    }

    public static void getReversematrixay(int matrix[]) {
        int n = matrix.length;
        int s = 0;
        int e = n - 1;
        while (s < e) {
            int temp = matrix[s];
            matrix[s] = matrix[e];
            matrix[e] = temp;
            s++;
            e--;
        }

        System.out.print("Reverse of matrixay: ");
        for (int i = 0; i < matrix.length; i++) {
            System.out.print(matrix[i] + ",");
        }
    }

}
