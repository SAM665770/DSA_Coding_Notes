package Strings;

import java.util.*;

// brute force simple method
/* public class Strings {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        String palindrome = "";

        for (int i = 0; i < str.length(); i++) {
            palindrome = str.charAt(i) + palindrome;
        }
        System.out.println("Original word: " + str);
        System.out.println("Reverse word: " + palindrome);
        if (str.equals(palindrome))
            System.out.println(str + " is a palindrome string");
        else
            System.out.println("Not a palindrome string");
    }
} */

public class Strings {
    public static void main(String args[]) {

        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter a string: ");
        // String str = sc.next();

        // // System.out.println(isPalindrome(str));
        // System.out.println(getShortestPath(str));

        // String fruits[] = {"apple","banana","mango"};
        // System.out.println(largestString(fruits));

        // System.out.println(capitalizeWord("hi, i am samridh"));

        // System.out.println(getDecompressedString("aaaabbcccdd"));

        System.out.println(stringBuilderCompressedString("aaaabbcccdd"));
    }

    // string compression using StringBuilder(efficient)
    public static String stringBuilderCompressedString(String str) {
        StringBuilder sb = new StringBuilder("");
        for (int i = 0; i < str.length(); i++) {
            Integer count = 1;
            while (i < str.length() - 1 && str.charAt(i) == str.charAt(i + 1)) {
                count++;
                i++;
            }
            sb.append(str.charAt(i));
            if (count > 1) {
                sb.append(count);
            }
        }
        return sb.toString();
    }

    // string compression using string(inefficient)
    public static String getDecompressedString(String str) { // O(n)
        String newStr = "";
        for (int i = 0; i < str.length(); i++) {
            Integer count = 1;
            while (i < str.length() - 1 && str.charAt(i) == str.charAt(i + 1)) {
                count++;
                i++;
            }
            newStr += str.charAt(i);
            if (count > 1) {
                newStr += count.toString();
            }
        }
        return newStr;
    }

    public static String capitalizeWord(String str) {
        StringBuilder sb = new StringBuilder("");

        for (int i = 0; i < str.length(); i++) {
            if (i == 0)
                sb.append(Character.toUpperCase(str.charAt(i)));
            else if (str.charAt(i - 1) == ' ' && i < str.length() - 1)
                sb.append(Character.toUpperCase(str.charAt(i)));
            else
                sb.append(str.charAt(i));
        }
        return sb.toString();

    }

    public static String largestString(String matrix[]) {
        String largest = matrix[0];
        for (int i = 1; i < matrix.length; i++) {
            if (largest.compareTo(matrix[i]) < 0) {
                largest = matrix[i];
            }
        }
        return largest;
    }

    // optimized method
    public static boolean isPalindrome(String str) {
        int n = str.length();
        for (int i = 0; i < n / 2; i++) {
            if (str.charAt(i) != str.charAt(n - i - 1)) {
                return false;
            }
        }
        return true;
    }

    public static double getShortestPath(String str) {
        int x = 0, y = 0;

        for (int i = 0; i < str.length(); i++) {
            // South
            if (str.charAt(i) == 'S') {
                y--;
            }
            // North
            if (str.charAt(i) == 'N') {
                y++;
            }
            // East
            if (str.charAt(i) == 'E') {
                x++;
            }
            // West
            if (str.charAt(i) == 'W') {
                x--;
            }
        }

        int x2 = x * x;
        int y2 = y * y;
        return (double) Math.sqrt(x2 + y2);
    }

}
