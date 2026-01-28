public class Submatrixays {
    public static void main(String args[]) {
        int matrix[] = { 2, 4, 6, 8, 10 };
        printSubmatrixays(matrix);
    }

    public static void printSubmatrixays(int matrix[]) {
        int ts = 0;
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                for (int k = i; k <= j; k++) {
                    System.out.print(matrix[k] + ",");

                }
                ts++;
                System.out.println();
            }
            System.out.println();
        }
        System.out.println("Total submatrixays: " + ts);
    }
}

// Formula => (n*(n+1))/2
