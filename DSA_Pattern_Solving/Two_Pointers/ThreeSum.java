import java.util.*;

public class ThreeSum {
    // Brute Force Approach
    // Time Complexity:
    // O(n³)

    // Space Complexity: O(k)
    // k is the number of unique triplets found
    // HashSet and result list store the triplets

    public static List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> result = new HashSet<>();
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                for (int k = j + 1; k < n; k++) {
                    if (nums[i] + nums[j] + nums[k] == 0) {
                        List<Integer> triplet = Arrays.asList(nums[i], nums[j], nums[k]);
                        Collections.sort(triplet); // avoid duplicates
                        result.add(triplet);
                    }
                }
            }
        }
        return new ArrayList<>(result);
    }

    // Optimal Approach (Two Pointer)

    // Time Complexity: O(n²)
    // - Arrays.sort() takes O(nlogn)
    // - Outer loop runs n times
    // - Inner two pointer loop runs n times
    // - Total: O(nlogn) + O(n²) = O(n²)

    // Space Complexity: O(1)
    // - Only using constant extra space for variables
    // - Result list not counted as per convention
    public static List<List<Integer>> threeSum2(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int left = i + 1;
            int right = nums.length - 1;
            int sum = -1 * nums[i];
            while (left < right) {
                int s = nums[left] + nums[right];
                if (s == sum) {
                    List<Integer> list = Arrays.asList(nums[i], nums[left], nums[right]);
                    result.add(list);
                    left++;
                    right--;
                    while (left < nums.length && nums[left] == nums[left - 1]) {
                        left++;
                    }

                    while (right > 0 && nums[right] == nums[right + 1]) {
                        right--;
                    }

                } else if (s < sum) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return result;
    }

    public static void main(String args[]) {
        int arr[] = { -1, 0, 1, 2, -1, -4 };
        // List<List<Integer>> result = threeSum(arr);
        List<List<Integer>> result = threeSum2(arr);
        System.out.println(result);
    }
}
