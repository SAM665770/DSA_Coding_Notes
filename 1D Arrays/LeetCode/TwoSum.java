import java.util.*;

public class TwoSum {
    public static void main(String args[]) {
        int matrix[] = { 2, 6,5,8,11 };
        int target = 14;
        // int result[] = twoSum(matrix, target);
        // int result[] = twoSum2(matrix, target);
        int result[] = twoSum3(matrix, target);
        for (int i = 0; i < 2; i++) {
            System.out.print(result[i] + " ");
        }
    }

    // Brute Force Approach
    // Time Complexity => O(n2)
    public static int[] twoSum(int[] matrix, int target) {
        int result[] = new int[2];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = i + 1; j < matrix.length; j++) {
                if (matrix[i] + matrix[j] == target) {
                    result[0] = i;
                    result[1] = j;
                }
            }
        }
        return result; // no solution found
    }

    // Better Solution (using HashMap)
    // TC => O(N), SC => O(N)
    public static int[] twoSum2(int[] nums,int target){
        int ans[] = new int[2];
        ans[0] = -1;
        ans[1] = -1;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int num = nums[i];
            int moreNeeded = target-num;
            if(map.containsKey(moreNeeded)){
                ans[0] = map.get(moreNeeded);
                ans[1] = i;
                return ans;
            }
            map.put(nums[i],i);
        }
        return ans;
    }

    //  (Two-Pointer)
    // TC => O(N log n), SC=> O(1)
    public static int[] twoSum3(int nums[],int target){
        int i=0,j=nums.length-1; //pointers
        int ans[] = new int[2];
        ans[0] = -1;
        ans[1] = -1;

        Arrays.sort(nums);
        while(i<j){
            if(nums[i]+nums[j]==target){
                ans[0] = i;
                ans[1] = j;
                return ans;
            }else if(nums[i]+nums[j]<target){
                i++;
            }else{
                j--;
            }
        }
        return ans;

    }
}


