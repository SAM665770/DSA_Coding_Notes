import java.util.Stack;

public class NextGreaterElement {

    // Brute Force Approach
    // Time Complexity: O(n²)
    // Space Complexity: O(n)
    /*
     * public static void nextGreaterElement(int arr[]) {
     * int res[] = new int[arr.length];
     * for (int i = 0; i < arr.length; i++) {
     * res[i] = -1;
     * for (int j = i + 1; j < arr.length; j++) {
     * if (arr[j] > arr[i]) {
     * res[i] = arr[j];
     * break;
     * }
     * }
     * 
     * }
     * printArr(res);
     * }
     */

    public static void nextGreaterElement(int arr[]) {
        Stack<Integer> s = new Stack<>();
        int nextGreater[] = new int[arr.length];

        for (int i = arr.length - 1; i >= 0; i--) {
            while (!s.isEmpty() && arr[i] >= arr[s.peek()]) {
                s.pop();
            }

            if (s.isEmpty()) {
                nextGreater[i] = -1;
            } else {
                nextGreater[i] = arr[s.peek()];
            }

            s.push(i);
        }

        printArr(nextGreater);
    }

    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String args[]) {
        int arr[] = { 6, 8, 0, 1, 3 };
        nextGreaterElement(arr);
    }
}
