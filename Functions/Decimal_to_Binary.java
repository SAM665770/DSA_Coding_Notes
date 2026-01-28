public class Decimal_to_Binary {
    public static void main(String args[]) {
        int n = 9;
        System.out.println("Binary equivalent of decimal number " + n + " is " + getBinary(n));
    }

    public static int getBinary(int n) {
        int binNum = 0;
        int p = 1;
        while (n > 0) {
            int rem = n % 2;
            binNum = (rem*p) + binNum;
            p = p * 10;
            n /= 2;
        }
        return binNum;
    }
}
