import java.util.*;

public class FourSum {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        int n=nums.length;
        for(int i=0;i<n-3;i++){
            if(i>0 && nums[i]==nums[i-1]){
                continue;
            }
            for(int j=i+1;j<n-2;j++){
                if(j>i+1 && nums[j]==nums[j-1]){
                    continue;
                }
                int left=j+1;
                int right=n-1;
                long sum = (long)target - nums[i];
                while(left<right){
                    long s = (long)nums[j] + nums[left] + nums[right];
                    if(s==sum){
                        List<Integer> list = Arrays.asList(nums[i],nums[j],nums[left],nums[right]);
                        result.add(list); 

                        left++;
                        right--;
                        while(left<n-1 && nums[left]==nums[left-1]){
                            left++;
                        }
                        while(right>0 && nums[right]==nums[right+1]){
                            right--;
                        }
                    }else if(s<sum){
                        left++;
                    }else{
                        right--;
                    }
                }
            }
        }
        return result;
    }

    public static void main(String args[]){
        FourSum solution = new FourSum();
        int[] nums = {1, 0, -1, 0, -2, 2};
        int target = 0;
        List<List<Integer>> result = solution.fourSum(nums, target);
        System.out.println(result);
    }
}
