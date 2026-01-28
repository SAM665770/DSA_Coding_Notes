import java.util.Arrays;

public class ThreeSumClosest {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int max_diff = Integer.MAX_VALUE;
        int res_sum = 0;

        for (int i = 0; i < nums.length - 1; i++) {
            int left = i + 1;
            int right = nums.length - 1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                int diff = Math.abs(sum - target);
                if (diff < max_diff) {
                    max_diff = diff;
                    res_sum = sum;
                }
                if (sum == target) {
                    return target;
                } else if (sum < target) {
                    left++;
                } else {
                    right--;
                }

            }
        }
        return res_sum;
    }

    public static void main(String[] args) {
        ThreeSumClosest solution = new ThreeSumClosest();

        // Test case 1
        int[] nums1 = { -1, 2, 1, -4 };
        int target1 = 1;
        System.out.println("Test case 1: " + solution.threeSumClosest(nums1, target1)); // Expected output: 2

        // Test case 2
        int[] nums2 = { 0, 0, 0 };
        int target2 = 1;
        System.out.println("Test case 2: " + solution.threeSumClosest(nums2, target2)); // Expected output: 0

        // Test case 3
        int[] nums3 = { 1, 1, 1, 0 };
        int target3 = 100;
        System.out.println("Test case 3: " + solution.threeSumClosest(nums3, target3)); // Expected output: 3
    }
}
