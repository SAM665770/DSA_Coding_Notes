import java.util.*;

public class MergeSortedArray {
    // Time Complexity: O((m+n)log(m+n)) - due to Arrays.sort()
    // Space Complexity: O(1) - in-place modification
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m+n-1;
        int j = 0;
        if(n>0){
            while(j<n){
                nums1[i] = nums2[j];
                i--;
                j++;
            }
        }
        Arrays.sort(nums1);
    }

    // Optimal Two-Pointer Approach
    // Time Complexity: O(m+n) - single pass through both arrays
    // Space Complexity: O(1) - in-place modification
    public void merge2(int[] nums1, int m, int[] nums2, int n) {
        int i = m-1;
        int j = n-1;
        int k = m+n-1;

        while(i>=0 && j>=0){
            if(nums1[i]>nums2[j]){
                nums1[k] = nums1[i];
                i--;
            }else{
                nums1[k] = nums2[j];
                j--;
            }
            k--;
        }

        while(j>=0){
            nums1[k] = nums2[j];
            j--;k--;
        }
    }

    public static void main(String[] args) {
        MergeSortedArray solution = new MergeSortedArray();
        int[] nums1 = {1, 2, 3, 0, 0, 0};
        int[] nums2 = {2, 5, 6};
        
        solution.merge(nums1, 3, nums2, 3);
        System.out.println(Arrays.toString(nums1));
    }
}
