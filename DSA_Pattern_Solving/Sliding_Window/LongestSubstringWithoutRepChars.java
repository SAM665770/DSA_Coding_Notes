import java.util.*;

class Solution {
    // Brute Force Approach
    // Time Complexity: O(n²) - nested loops iterate through all substrings
    // Space Complexity: O(min(n, m)) - where n is string length, m is charset size
    public int lengthOfLongestSubstringBrute(String s) {
        if(s.length() == 0) return 0;

        int n = s.length();
        int len = 0;
        // iterate through each starting position
        for(int i = 0; i < n; i++) {
            Set<Character> set = new HashSet<>();
            // expand window from position i
            for(int j = i; j < n; j++) {
                char ch = s.charAt(j);
                // if duplicate found, update length and break
                if(set.contains(ch)) {
                    len = Math.max(len, j - i);
                    break;
                } else {
                    set.add(ch);
                    len = Math.max(len, j - i + 1);
                }
            }
        }
        return len == 0 ? s.length() : len;
    }

    // Optimal Approach - Sliding Window Technique
    // Time Complexity: O(n) - each character is visited at most twice (once by j, once by i)
    // Space Complexity: O(min(n, m)) - where n is string length, m is charset size (max 128 for ASCII)
    public int lengthOfLongestSubstring(String s) {
        
        int i = 0; // left pointer
        int j = 0; // right pointer
        int n = s.length();
        int len = 0;

        Set<Character> set = new HashSet<>();
        while(j < n) {
            char ch = s.charAt(j);
            // remove characters from left until no duplicate
            while(set.contains(ch)) {
                set.remove(s.charAt(i));
                i++;
            }
            set.add(ch); // add current character
            len = Math.max(len, j - i + 1); // update max length
            j++; // move right pointer
        }

        return len;
    }

    // More Optimized Approach - Sliding Window with HashMap
    // Time Complexity: O(n) - single pass through string
    // Space Complexity: O(min(n, m)) - where n is string length, m is charset size
    public int lengthOfLongestSubstringOptimized(String s) {
        if(s == null || s.length() == 0) return 0;

        int i = 0; // left pointer
        int n = s.length();
        int maxLen = 0;

        // map stores character and its last seen index
        Map<Character, Integer> map = new HashMap<>();
        for(int j = 0; j < n; j++) { // j is right pointer
            char ch = s.charAt(j);
            // if character already exists, move left pointer to skip duplicate
            if(map.containsKey(ch)) {
                i = Math.max(i, map.get(ch) + 1);
            }

            map.put(ch, j); // update character's last index
            maxLen = Math.max(maxLen, j - i + 1); // update max length
        }

        return maxLen;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        
        System.out.println(sol.lengthOfLongestSubstring("abcabcbb")); // 3
        System.out.println(sol.lengthOfLongestSubstring("bbbbb"));    // 1
        System.out.println(sol.lengthOfLongestSubstring("pwwkew"));   // 3
        System.out.println(sol.lengthOfLongestSubstring(""));         // 0
    }
}
