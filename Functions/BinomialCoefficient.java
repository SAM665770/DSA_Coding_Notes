import java.util.*;

public class BinomialCoefficient {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value of n and r");
        int n = sc.nextInt();
        int r = sc.nextInt();
        int binomialCoeff = getFactorial(n) / (getFactorial(r) * getFactorial(n - r));
        System.out.println("Binomial Coefficient is: " + binomialCoeff);
    }

    public static int getFactorial(int n) {
        int f = 1;
        for (int i = 1; i <= n; i++) {
            f *= i;
        }
        return f;
    }
}
