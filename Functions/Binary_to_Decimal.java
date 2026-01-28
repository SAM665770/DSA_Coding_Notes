public class Binary_to_Decimal {
    public static void main(String args[]) {
        int n = 111;
        System.out.println("Decimal conversion on binary number " + n + " is " + getDecimalNumber(n));
    }

    public static int getDecimalNumber(int n) {
        int pow = 0;
        int result = 0;
        while (n > 0) {
            int d = n % 10;
            result = (int) (result + (d * Math.pow(2, pow)));
            pow++;
            n /= 10;
        }
        return result;
    }
}
