

public class Question1 {
    public static void main(String args[]) {
        int[][] matrix = { { 4, 7, 8 }, { 8, 8, 7 } };
        System.out.println(getSevens(matrix));
    }

    public static int getSevens(int matrix[][]) {
        int c = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] == 7)
                    c++;
            }
        }
        return c;
    }
}
