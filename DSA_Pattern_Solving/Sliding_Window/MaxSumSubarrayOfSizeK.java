public class MaxSumSubarrayOfSizeK {
    // Brute Force Approach
    // Time Complexity: O(n*k) - outer loop runs n-k+1 times, inner loop runs k
    // times
    // Space Complexity: O(1) - only using constant extra space
    public int maxSubarraySum(int[] arr, int k) {
        int sum = 0;
        int res_sum = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length - k + 1; i++) {
            sum = sum + arr[i];
            for (int j = i + 1; j < k + i; j++) {
                sum = sum + arr[j];
            }
            res_sum = Math.max(res_sum, sum);
            sum = 0;
        }
        return res_sum;

    }

    // Optimal Approach - Sliding Window Technique
    // Time Complexity: O(n) - single pass through array
    // Space Complexity: O(1) - only using constant extra space
    public int maxSubarraySum2(int[] arr, int k) {
        int low = 0;
        int high = k - 1;
        int sum = 0;
        int res_sum = Integer.MIN_VALUE;

        // sum of first window
        for (int i = low; i <= high; i++) {
            sum = sum + arr[i];
        }
        res_sum = sum;

        // slide the window
        while (high < arr.length) {
            low++;
            high++;
            if (high == arr.length) {
                break;
            }
            sum = sum - arr[low - 1] + arr[high];
            res_sum = Math.max(sum, res_sum);
        }
        return res_sum;
    }

    // Optimal Approach - Sliding Window Technique
    // Time Complexity: O(n) - single pass through array
    // Space Complexity: O(1) - only using constant extra space
    public int maxSubarraySum3(int[] arr, int k) {
        int n = arr.length;
        if (n < k)
            return 0;

        int windowSum = 0;
        int maxSum = Integer.MIN_VALUE;

        // sum of first k elements
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }
        maxSum = windowSum;

        // slide the window
        for (int i = k; i < n; i++) {
            windowSum += arr[i] - arr[i - k];
            maxSum = Math.max(maxSum, windowSum);
        }

        return maxSum;
    }

    public static void main(String args[]) {
        MaxSumSubarrayOfSizeK solution = new MaxSumSubarrayOfSizeK();
        int[] arr = { 2, 1, 5, 1, 3, 2 };
        int k = 3;
        int result = solution.maxSubarraySum2(arr, k);
        System.out.println(result);
    }
}
