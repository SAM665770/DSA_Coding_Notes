
public class Ques2 {
    public static void main(String args[]) {
        String matrix[] = { "zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine" };
        stringNumbers(matrix, 2019);
    }

    public static void stringNumbers(String matrix[], int n) {
        // base case
        if (n == 0) {
            return;
        }

        // kaam
        int lastDigit = n % 10;
        stringNumbers(matrix, n / 10);
        System.out.print(matrix[lastDigit] + " ");

    }
}
