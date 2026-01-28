

public class Question3 {
    public static void main(String args[]) {
        int matrix[][] = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
        System.out.println("Original Matrix:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Transpose Matrix:");
        printTranspose(matrix);
    }

    public static void printTranspose(int matrix[][]) {
        // for(int i=0;i<matrix.length;i++){
        // for(int j=0;j<matrix[0].length;j++){
        // System.out.print(matrix[j][i]+" ");
        // }
        // System.out.println();
        // }

        int row = matrix.length;
        int col = matrix[0].length;
        int transpose[][] = new int[col][row];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                transpose[j][i] = matrix[i][j];
            }
        }

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(transpose[i][j] + " ");
            }
            System.out.println();
        }
    }
}
