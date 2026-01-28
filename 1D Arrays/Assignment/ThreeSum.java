import java.util.*;

public class ThreeSum {
    public static void main(String args[]){
        int nums[] = {-1, 0,  1, 2, -1, -4};
        System.out.println(threeSum(nums));
    }   

    // Time Complexity => O(n2)
    public static List<List<Integer>> threeSum(int[] nums){
        int n = nums.length;
        Arrays.sort(nums); //Sort the array
        Set<List<Integer>> set = new HashSet<>();
        List<List<Integer>> result = new ArrayList<>();

        int s=0;
        int e=n-1;
        int mid=e-1;

        while(e>=2){
            while(s<mid){
                int sum = nums[s]+nums[mid]+nums[e];

                if(sum==0){
                    // Add the triplet to the set to avoid duplicates
                    set.add(Arrays.asList(nums[s],nums[mid],nums[e]));
                    s++;
                    mid--;
                }
                else if(sum<0)
                s++;
                else
                mid--;
            }
            e--; // Move to the next potential "high" value
            mid=e-1; // Reset mid to just before high
            s=0;
        }

        //Convert the set to a list for result
        result.addAll(set);
        return result;

    }
}
