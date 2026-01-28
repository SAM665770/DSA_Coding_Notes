public class MinimumSizeSubarraySum {
    // Brute Force Approach
    // Time Complexity: O(n²) - nested loops iterate through all subarrays
    // Space Complexity: O(1) - only using constant extra space
    public int minSubArrayLen(int target, int[] nums) {
        int l=0;
        int final_l=Integer.MAX_VALUE;
        int sum=0;
        boolean flag=false;
        for(int i=0;i<nums.length;i++){
            for(int j=i;j<nums.length;j++){
                sum = sum+nums[j];
                if(sum>=target){
                    flag=true;
                    l=j-i+1;
                    final_l=Math.min(final_l,l);
                }
            }
            sum=0;
        }
        if(flag==false){
            return 0;
        }else{
            return final_l;
        }
    }

    // Optimal Approach - Sliding Window Technique
    // Time Complexity: O(n) - each element visited at most twice (once by high, once by low)
    // Space Complexity: O(1) - only using constant extra space
    public int minSubArrayLen2(int target, int[] nums) {
        int low = 0;
        int high = 0;
        int n = nums.length;
        int sum = 0;
        int res = Integer.MAX_VALUE;
        boolean flag=false;

        while (high < n) {
            sum = sum + nums[high];
            while (sum >= target) {
                flag=true;
                int len = high - low + 1;
                res = Math.min(res, len);
                sum = sum - nums[low];
                low++;
            }
            high++;
        }
        if(flag==false){
            return 0;
        }else{
            return res;
        }
    }

    public static void main(String args[]){
        MinimumSizeSubarraySum solution = new MinimumSizeSubarraySum();
        int[] nums = {2, 3, 1, 2, 4, 3};
        int target = 7;
        int result = solution.minSubArrayLen2(target, nums);
        System.out.println(result);
    }
}
