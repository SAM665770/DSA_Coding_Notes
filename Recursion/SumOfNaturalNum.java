package Recursion;

public class SumOfNaturalNum {
    public static void main(String args[]) {
        System.out.println(printNum(5));
    }

    public static int printNum(int n) {
        if (n == 1) {
            return 1;
        }
        return n + printNum(n - 1);
    }
}
