// Given two integer arrays nums1 and nums2, return an array of their intersection. Each element in the result must be unique and you may return the result in any order.

// Example 1:

// Input: nums1 = [1,2,2,1], nums2 = [2,2]
// Output: [2]

// Example 2:

// Input: nums1 = [4,9,5], nums2 = [9,4,9,8,4]
// Output: [9,4]
// Explanation: [4,9] is also accepted.



import java.util.*;

public class IntersectionOfTwomatrixays {
    public static void main(String args[]) {
        // int nums1[] = {1,2,2,1};
        // int nums2[] = {2,2};

        int nums1[] = { 4, 9, 5 };
        int nums2[] = { 9, 4, 9, 8, 4 };
        int matrix[] = intersection(nums1, nums2);
        for (int i = 0; i < matrix.length; i++) {
            System.out.print(matrix[i] + " ");
        }
    }

    public static int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < nums1.length; i++) {
            for (int j = 0; j < nums2.length; j++) {
                if (nums1[i] == nums2[j]) {
                    set.add(nums1[i]);
                }
            }
        }

        int idx = 0;
        int matrix[] = new int[set.size()];
        for (int i : set) {
            matrix[idx++] = i;
        }

        return matrix;
    }

    // TC, SC => O(n)
    public int[] intersection2(int[] nums1, int[] nums2) {
        int[] matrix = new int[1001];

        for (int n : nums1) {
            matrix[n] = 1;
        }

        int count = 0;

        for (int m : nums2) {
            if (matrix[m] == 1) {
                count++;
                matrix[m] = 2;
            }
        }

        int[] result = new int[count];
        int l = 0;
        for (int k : nums2) {
            if (matrix[k] == 2) {
                result[l++] = k;
                matrix[k] = 1;
            }
        }

        return result;
    }

}