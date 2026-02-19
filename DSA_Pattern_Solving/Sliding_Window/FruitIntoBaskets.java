import java.util.*;

class FruitIntoBaskets {
    // Brute Force Approach
    // Time Complexity: O(n²) - nested loops iterate through all subarrays
    // Space Complexity: O(1) - set stores at most 3 elements
    public int totalFruit(int[] fruits) {
        int n = fruits.length;
        int maxLen = 0;

        // iterate through each starting position
        for (int i = 0; i < n; i++) {
            Set<Integer> set = new HashSet<>();
            // expand window from position i
            for (int j = i; j < n; j++) {
                set.add(fruits[j]);
                // if more than 2 types, break
                if (set.size() > 2) {
                    break;
                }
                maxLen = Math.max(maxLen, j - i + 1); // update max length
            }
        }
        return maxLen;
    }

    // Optimal Approach - Sliding Window with HashMap
    // Time Complexity: O(n) - each element visited at most twice (once by j, once by i)
    // Space Complexity: O(1) - map stores at most 3 fruit types
    public int totalFruitOptimal(int[] fruits) {
        int n = fruits.length;
        int maxLen = 0;
        int i = 0; // left pointer
        int j = 0; // right pointer
        
        // map stores fruit type and its count
        Map<Integer, Integer> map = new HashMap<>();
        while(j < n) {
            // add current fruit to map
            map.put(fruits[j], map.getOrDefault(fruits[j], 0) + 1);

            // shrink window if more than 2 types
            while(map.size() > 2) {
                map.put(fruits[i], map.get(fruits[i]) - 1);
                // remove fruit type if count becomes 0
                if(map.get(fruits[i]) == 0) {
                    map.remove(fruits[i]);
                }
                i++; // move left pointer
            }

            maxLen = Math.max(maxLen, j - i + 1); // update max length
            j++; // move right pointer
        }

        return maxLen;
    }

    public static void main(String[] args) {
        FruitIntoBaskets sol = new FruitIntoBaskets();

        System.out.println(sol.totalFruit(new int[] { 1, 2, 1 })); // 3
        System.out.println(sol.totalFruit(new int[] { 0, 1, 2, 2 })); // 3
        System.out.println(sol.totalFruit(new int[] { 1, 2, 3, 2, 2 })); // 4
    }
}
