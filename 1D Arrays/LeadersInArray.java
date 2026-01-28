import java.util.*;

public class LeadersInArray {
    public static void main(String args[]) {
        int arr[] = { 4, 7, 1, 0 };
        // System.out.println(findLeaders(arr));
        System.out.println(printLeaders(arr));
    }

    // TC => O(N^2), SC=>O(N)
    public static ArrayList<Integer> findLeaders(int arr[]) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            boolean leader = true;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] > arr[i]) {
                    leader = false;
                    break;
                }
            }
            if (leader)
                list.add(arr[i]);
        }
        return list;
    }

    // TC => O(N), SC=>O(N)
    public static ArrayList<Integer> printLeaders(int[] arr) {
        int n = arr.length;
        ArrayList<Integer> ans = new ArrayList<>();

        // Last element of an array is always a leader,
        // push into ans array.
        int max = arr[n - 1];

        ans.add(arr[n - 1]);

        // Start checking from the end whether a number is greater
        // than max no. from right, hence leader.
        for (int i = n - 2; i >= 0; i--)
            if (arr[i] > max) {
                ans.add(arr[i]);
                max = arr[i];
            }
        Collections.sort(ans, Collections.reverseOrder());
        return ans;

    }
}
