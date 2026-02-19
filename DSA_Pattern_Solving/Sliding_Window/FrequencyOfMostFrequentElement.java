import java.util.Arrays;

public class FrequencyOfMostFrequentElement {
    
    // BRUTE FORCE APPROACH
    // Time Complexity: O(n^2) - nested loops iterate through array
    // Space Complexity: O(1) - only using constant extra space
    // 
    // BOTTLENECK: The inner loop recalculates sum for every window starting at i
    // WHY OPTIMAL NEEDED: For large arrays, O(n^2) becomes too slow
    // WHAT OPTIMAL SOLVES: Uses sliding window to maintain sum in O(1) instead of recalculating,
    //                       reducing time complexity from O(n^2) to O(n log n)
    public int maxFrequencyBruteForce(int[] nums, int k) {
        int maxFreq = 0;
        Arrays.sort(nums);
        
        for(int i = 0; i < nums.length; i++) {
            int sum = 0;
            for(int j = i; j < nums.length; j++) {
                sum = sum + nums[j];
                int total = nums[j] * (j - i + 1);
                int x = total - sum;
                if(x > k) {
                    break;
                }
                maxFreq = Math.max(maxFreq, j - i + 1);
            }
        }
        
        return maxFreq;
    }
    
    public static void main(String[] args) {
        FrequencyOfMostFrequentElement solution = new FrequencyOfMostFrequentElement();
        
        int[] nums = {1, 10, 16, 17, 19};
        int k = 5;
        int result = solution.maxFrequencyBruteForce(nums, k);
        System.out.println("Max Frequency: " + result);
    }
}
