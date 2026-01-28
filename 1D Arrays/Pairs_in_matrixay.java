public class Pairs_in_matrixay {
    public static void main(String args[]) {
        int matrix[] = { 2, 4, 6, 8, 10 };
        System.out.println("All possible pairs are: ");
        findPairs(matrix);
    }

    public static void findPairs(int matrix[]) {
        int tp = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = i + 1; j < matrix.length; j++) {
                System.out.print("(" + matrix[i] + "," + matrix[j] + "),");
                tp++;
            }
            System.out.println();
        }
        System.out.println("Total pairs = " + tp);
    }
}

// Time Complexity => O(n2)
// Formula to find pairs => (n(n-1))/2
