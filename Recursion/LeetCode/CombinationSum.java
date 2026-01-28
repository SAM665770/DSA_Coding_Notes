// Given an array of distinct integers candidates and a target integer target, return a list of all unique combinations of candidates where the chosen numbers sum to target. You may return the combinations in any order.

// The same number may be chosen from candidates an unlimited number of times. Two combinations are unique if the frequency of at least one of the chosen numbers is different.

// The test cases are generated such that the number of unique combinations that sum up to target is less than 150 combinations for the given input.

 

// Example 1:

// Input: candidates = [2,3,6,7], target = 7
// Output: [[2,2,3],[7]]
// Explanation:
// 2 and 3 are candidates, and 2 + 2 + 3 = 7. Note that 2 can be used multiple times.
// 7 is a candidate, and 7 = 7.
// These are the only two combinations.
// Example 2:

// Input: candidates = [2,3,5], target = 8
// Output: [[2,2,2,2],[2,3,3],[3,5]]
// Example 3:

// Input: candidates = [2], target = 1
// Output: []
 

// Constraints:

// 1 <= candidates.length <= 30
// 2 <= candidates[i] <= 40
// All elements of candidates are distinct.
// 1 <= target <= 40

import java.util.ArrayList;
import java.util.List;

public class CombinationSum {
    public static void main(String[] args){
        int arr[] = {2,3,6,7};
        int target = 7;
        System.out.println(combinationSum(arr, target));
    }

    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        findCombinations(0, candidates, target, ans, new ArrayList<>());
        return ans;
    }

    public static void findCombinations(int idx,int[] arr,int target,List<List<Integer>> ans,List<Integer> list){
        // base case
        if(idx==arr.length){
            if(target==0){
                ans.add(new ArrayList<>(list));
            }
            return;
        }

        // recursion
        if(arr[idx]<=target){
            list.add(arr[idx]);
            // pick
            findCombinations(idx, arr, target-arr[idx], ans, list);
            list.remove(list.size()-1);
        }
        // not pick 
        findCombinations(idx+1, arr, target, ans, list);
    }
}

// Time Complexity
// The code tries every possible way to add up numbers to reach the target.
// For each number, you can either use it (as many times as you want) or skip it and move to the next.
// This means the number of possible combinations grows very fast as the target gets bigger—almost exponentially.
// In the worst case, the number of steps is about O(2^T × n), where T is the target and n is the number of different numbers you can use.

// Space Complexity
// The code uses recursion, so the deepest it can go is about T steps (if you keep picking the smallest number).
// It also stores all the valid combinations it finds. If there are k valid combinations, and each can be up to T numbers long, the space needed is about O(T × k).
// So, the space is mostly used for storing the answers, not for the recursion itself.

