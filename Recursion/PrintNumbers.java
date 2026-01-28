package Recursion;

public class PrintNumbers {
    public static void main(String args[]) {
        printDecreasingOrder(10);
        printInc(5);
    }

    public static void printDecreasingOrder(int n) {
        if (n == 1) {
            System.out.println(n);
            return;
        }
        System.out.print(n + " ");
        printDecreasingOrder(n - 1);
    }

    public static void printInc(int n) {
        if (n == 1) {
            System.out.print(n+" ");
            return;
        }
        printInc(n - 1);
        System.out.print(n + " ");
    }
}
