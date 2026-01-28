public class SetMatrixZeroes {
    public static void main(String args[]) {
        int matrix[][] = { { 1, 1, 1 }, { 1, 0, 1 }, { 1, 1, 1 } };
        System.out.println("Original Matrix: ");
        printArr(matrix);

        System.out.println("Resultant Matrix: ");
        setZeroes(matrix);
        printArr(matrix);
    }

    public static void setZeroes(int[][] matrix) {
        int rowIdx = -1, colIdx = -1;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] == 0) {
                    rowIdx=i;
                    colIdx=j;
                    for (int x = 0; x < matrix.length; x++) {
                        for (int y = 0; y < matrix[0].length; y++) {
                            if (x==rowIdx || j == colIdx)
                                matrix[x][y] = 0;
                        }
                    }
                }
            }
        }

    }

    public static void printArr(int arr[][]) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
