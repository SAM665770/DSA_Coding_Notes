public class SingleNumber {
    public static void main(String args[]) {
        int matrix[] = { 10, 12, 8, 12, 6, 10, 6 };
        System.out.println("Unique number is: " + findUnique(matrix));
    }

    public static int findUnique(int matrix[]) {
        int uniq = 0;
        for (int i = 0; i < matrix.length; i++) {
            uniq = uniq ^ matrix[i];
        }
        return uniq;
    }
}
