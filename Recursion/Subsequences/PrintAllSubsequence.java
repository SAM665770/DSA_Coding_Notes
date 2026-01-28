import java.util.ArrayList;

public class PrintAllSubsequence {
    public static void main(String args[]) {
        // String str = "abc";
        // printSubsequences(str, 0, "");

        int arr[] = { 1, 2, 3 };
        printSubsequences2(new ArrayList<>(), 0, arr);
    }

    // Time Complexity => O(2^n), SC = O(n)
    public static void printSubsequences(String str, int idx, String newStr) {
        // base case
        if (idx == str.length()) {
            System.out.println(newStr);
            return;
        }

        // kaam
        char currChar = str.charAt(idx);

        // choose to be
        printSubsequences(str, idx + 1, newStr + currChar);

        // choose not to be
        printSubsequences(str, idx + 1, newStr);
    }

    public static void printSubsequences2(ArrayList<Integer> list, int i, int arr[]) {

        // base case
        if (i == arr.length) {
            System.out.println(list);
            return;
        }

        // recursion

        // take
        list.add(arr[i]);
        printSubsequences2(list, i + 1, arr);

        // backtrack: remove last element
        list.remove(list.size() - 1);

        // not take
        printSubsequences2(list, i + 1, arr);

    }
}
