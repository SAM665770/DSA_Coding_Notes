import java.util.*;

public class CircularArrayLoop {

    // Brute Force Approach - HashSet to track visited indices
    // Time Complexity: O(n²) - for each starting index, traverse up to n elements
    // Space Complexity: O(n) - HashSet to store visited indices
    public boolean circularArrayLoop(int[] nums) {
        // Check for all indices as starting points
        for (int i = 0; i < nums.length; i++) {
            Set<Integer> set = new HashSet<>();
            set.add(i);
            boolean isPos = nums[i] > 0;
            int currIdx = i;

            while (true) {
                int nextIdx = calcNextIdx(nums, currIdx);

                // Check if direction changes
                if (isPos && nums[nextIdx] < 0)
                    break;
                if (!isPos && nums[nextIdx] > 0)
                    break;

                // Detect cycle
                if (set.contains(nextIdx)) {
                    // Cycle detected - check if length > 1
                    if (currIdx != nextIdx) {
                        return true;
                    } else {
                        break; // Self loop (length 1)
                    }
                } else {
                    set.add(nextIdx);
                }

                currIdx = nextIdx;
            }
        }
        return false;
    }

    // Optimal Approach - HashSet with Path Marking
    // Time Complexity: O(n) - each element visited at most once due to marking
    // Space Complexity: O(n) - HashSet for current path only
    public boolean circularArrayLoopOptimal(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                continue; // Skip already processed elements
            }

            Set<Integer> set = new HashSet<>();
            set.add(i);
            boolean isPos = nums[i] > 0;
            int currIdx = i;

            while (true) {
                int nextIdx = calcNextIdx(nums, currIdx);

                // Check direction change
                if (isPos && nums[nextIdx] < 0)
                    break;
                if (!isPos && nums[nextIdx] > 0)
                    break;

                if (set.contains(nextIdx)) {
                    // Cycle detected - check if length > 1
                    if (currIdx != nextIdx) {
                        return true;
                    } else {
                        break; // Self loop (length 1)
                    }
                }

                set.add(nextIdx);
                currIdx = nextIdx;
            }

            // Mark all elements in this path as processed (key optimization)
            currIdx = i;
            if (isPos) {
                while (nums[currIdx] > 0) {
                    int nextIdx = calcNextIdx(nums, currIdx);
                    nums[currIdx] = 0; // Mark as processed
                    currIdx = nextIdx;
                }
            } else {
                while (nums[currIdx] < 0) {
                    int nextIdx = calcNextIdx(nums, currIdx);
                    nums[currIdx] = 0; // Mark as processed
                    currIdx = nextIdx;
                }
            }
        }
        return false;
    }

    // Most Optimal Approach - Floyd's Cycle Detection with Path Marking
    // Time Complexity: O(n) - each element visited at most once due to marking
    // Space Complexity: O(1) - no extra data structures needed
    public boolean circularArrayLoopMostOptimal(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                continue; // Skip already processed elements
            }

            boolean isPos = nums[i] > 0;
            int slow = i;
            int fast = i;

            do {
                slow = calcNextIdx(nums, slow);
                fast = calcNextIdx(nums, fast);

                // Check direction change for fast pointer
                if (isPos && nums[fast] < 0)
                    break;
                if (!isPos && nums[fast] > 0)
                    break;

                fast = calcNextIdx(nums, fast);

                // Check direction change for fast pointer again
                if (isPos && nums[fast] < 0)
                    break;
                if (!isPos && nums[fast] > 0)
                    break;

                if (slow == fast) {
                    // Cycle detected - check if length > 1
                    if (slow != calcNextIdx(nums, slow)) {
                        return true;
                    }
                    break;
                }
            } while (slow != fast);

            // Mark all elements in this path as processed
            int currIdx = i;
            if (isPos) {
                while (nums[currIdx] > 0) {
                    int nextIdx = calcNextIdx(nums, currIdx);
                    nums[currIdx] = 0; // Mark as processed
                    currIdx = nextIdx;
                }
            } else {
                while (nums[currIdx] < 0) {
                    int nextIdx = calcNextIdx(nums, currIdx);
                    nums[currIdx] = 0; // Mark as processed
                    currIdx = nextIdx;
                }
            }
        }
        return false;
    }


    public static int calcNextIdx(int[] nums, int curr) {
        int n = nums.length;
        int seq = nums[curr];

        if (seq > 0) {
            return (curr + seq) % n;
        } else {
            // Handle negative movement in circular array
            int mod = seq % n;
            int forward = n + mod;
            return (curr + forward) % n;
        }
    }

    public static void main(String[] args) {
        CircularArrayLoop solution = new CircularArrayLoop();

        // Test cases
        int[] nums1 = { 2, -1, 1, 2, 2 };
        System.out.println(solution.circularArrayLoop(nums1)); // true

        int[] nums2 = { -1, 2 };
        System.out.println(solution.circularArrayLoop(nums2)); // false

        int[] nums3 = { -2, 1, -1, -2, -2 };
        System.out.println(solution.circularArrayLoop(nums3)); // false
    }
}

// The Problem:

// Java's % operator with negatives gives negative results
// Example: -5 % 8 = -5 (not what we want for array indexing)

// Step-by-step breakdown:

// int mod = seq % n; // Get the negative remainder
// int forward = n + mod; // Convert to positive equivalent
// next = (next + forward) % n; // Move forward by that amount

// Example:

// Array length n = 8, current position curr = 3, move seq = -5
// mod = -5 % 8 = -5
// forward = 8 + (-5) = 3
// next = (3 + 3) % 8 = 6

// What's happening:

// Moving 5 steps backward from position 3
// Is the same as moving 3 steps forward from position 3
// Because in a circular array: backward 5 = forward (8-5) = forward 3

// Visual:

// Array: [0, 1, 2, 3, 4, 5, 6, 7]
// Start at index 3, move -5 steps:
// 3 → 2 → 1 → 0 → 7 → 6 (ends at index 6)

// Same as: 3 + 3 = 6 (moving 3 steps forward)

// Key Insight: n + (negative_mod) converts backward movement to equivalent
// forward movement in circular arrays.